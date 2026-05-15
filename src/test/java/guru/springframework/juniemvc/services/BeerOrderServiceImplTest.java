package guru.springframework.juniemvc.services;

import guru.springframework.juniemvc.entities.BeerOrder;
import guru.springframework.juniemvc.mappers.BeerOrderMapper;
import guru.springframework.juniemvc.models.BeerOrderDto;
import guru.springframework.juniemvc.repositories.BeerOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BeerOrderServiceImplTest {

    @Mock
    BeerOrderRepository beerOrderRepository;

    @Mock
    BeerOrderMapper beerOrderMapper;

    @InjectMocks
    BeerOrderServiceImpl beerOrderService;

    BeerOrder testOrder;
    BeerOrderDto testOrderDto;

    @BeforeEach
    void setUp() {
        testOrder = BeerOrder.builder()
                .id(1)
                .customerRef("Test Customer")
                .paymentAmount(new BigDecimal("50.00"))
                .status("NEW")
                .build();

        testOrderDto = BeerOrderDto.builder()
                .id(1)
                .customerRef("Test Customer")
                .paymentAmount(new BigDecimal("50.00"))
                .status("NEW")
                .build();
    }

    @Test
    void listOrders() {
        when(beerOrderRepository.findAll()).thenReturn(Collections.singletonList(testOrder));
        when(beerOrderMapper.beerOrderToBeerOrderDto(testOrder)).thenReturn(testOrderDto);

        List<BeerOrderDto> orders = beerOrderService.listOrders();

        assertThat(orders).hasSize(1);
        verify(beerOrderRepository).findAll();
    }

    @Test
    void getOrderById() {
        when(beerOrderRepository.findById(1)).thenReturn(Optional.of(testOrder));
        when(beerOrderMapper.beerOrderToBeerOrderDto(testOrder)).thenReturn(testOrderDto);

        Optional<BeerOrderDto> order = beerOrderService.getOrderById(1);

        assertThat(order).isPresent();
        assertThat(order.get().getCustomerRef()).isEqualTo("Test Customer");
    }

    @Test
    void saveNewOrder() {
        when(beerOrderMapper.beerOrderDtoToBeerOrder(any())).thenReturn(testOrder);
        when(beerOrderRepository.save(any())).thenReturn(testOrder);
        when(beerOrderMapper.beerOrderToBeerOrderDto(any())).thenReturn(testOrderDto);

        BeerOrderDto savedOrder = beerOrderService.saveNewOrder(testOrderDto);

        assertThat(savedOrder).isNotNull();
        verify(beerOrderRepository).save(any());
    }

    @Test
    void deleteOrder() {
        when(beerOrderRepository.existsById(1)).thenReturn(true);

        Boolean result = beerOrderService.deleteOrder(1);

        assertThat(result).isTrue();
        verify(beerOrderRepository).deleteById(1);
    }
}
