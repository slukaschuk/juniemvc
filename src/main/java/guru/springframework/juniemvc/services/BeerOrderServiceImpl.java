package guru.springframework.juniemvc.services;

import guru.springframework.juniemvc.entities.BeerOrder;
import guru.springframework.juniemvc.mappers.BeerOrderMapper;
import guru.springframework.juniemvc.models.BeerOrderDto;
import guru.springframework.juniemvc.repositories.BeerOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BeerOrderServiceImpl implements BeerOrderService {

    private final BeerOrderRepository beerOrderRepository;
    private final BeerOrderMapper beerOrderMapper;

    @Transactional(readOnly = true)
    @Override
    public List<BeerOrderDto> listOrders() {
        return beerOrderRepository.findAll()
                .stream()
                .map(beerOrderMapper::beerOrderToBeerOrderDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<BeerOrderDto> getOrderById(Integer id) {
        return beerOrderRepository.findById(id)
                .map(beerOrderMapper::beerOrderToBeerOrderDto);
    }

    @Transactional
    @Override
    public BeerOrderDto saveNewOrder(BeerOrderDto beerOrderDto) {
        BeerOrder beerOrder = beerOrderMapper.beerOrderDtoToBeerOrder(beerOrderDto);

        // Ensure bidirectional relationship is set for lines
        if (beerOrder.getBeerOrderLines() != null) {
            beerOrder.getBeerOrderLines().forEach(line -> line.setBeerOrder(beerOrder));
        }

        return beerOrderMapper.beerOrderToBeerOrderDto(beerOrderRepository.save(beerOrder));
    }

    @Transactional
    @Override
    public Optional<BeerOrderDto> updateOrder(Integer id, BeerOrderDto beerOrderDto) {
        AtomicReference<Optional<BeerOrderDto>> atomicReference = new AtomicReference<>();

        beerOrderRepository.findById(id).ifPresentOrElse(foundOrder -> {
            foundOrder.setCustomerRef(beerOrderDto.getCustomerRef());
            foundOrder.setPaymentAmount(beerOrderDto.getPaymentAmount());
            foundOrder.setStatus(beerOrderDto.getStatus());
            // In a real app, updating lines might be more complex
            atomicReference.set(Optional.of(beerOrderMapper
                    .beerOrderToBeerOrderDto(beerOrderRepository.save(foundOrder))));
        }, () -> {
            atomicReference.set(Optional.empty());
        });

        return atomicReference.get();
    }

    @Transactional
    @Override
    public Boolean deleteOrder(Integer id) {
        if (beerOrderRepository.existsById(id)) {
            beerOrderRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
