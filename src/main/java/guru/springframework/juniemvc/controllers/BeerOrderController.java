package guru.springframework.juniemvc.controllers;

import guru.springframework.juniemvc.models.BeerOrderDto;
import guru.springframework.juniemvc.services.BeerOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/beer-orders")
@RequiredArgsConstructor
class BeerOrderController {

    private final BeerOrderService beerOrderService;

    @GetMapping
    ResponseEntity<List<BeerOrderDto>> listOrders() {
        return new ResponseEntity<>(beerOrderService.listOrders(), HttpStatus.OK);
    }

    @GetMapping("/{orderId}")
    ResponseEntity<BeerOrderDto> getOrderById(@PathVariable("orderId") Integer orderId) {
        return beerOrderService.getOrderById(orderId)
                .map(orderDto -> new ResponseEntity<>(orderDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    ResponseEntity<BeerOrderDto> saveNewOrder(@Validated @RequestBody BeerOrderDto beerOrderDto) {
        BeerOrderDto savedOrder = beerOrderService.saveNewOrder(beerOrderDto);
        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }

    @PutMapping("/{orderId}")
    ResponseEntity<BeerOrderDto> updateOrder(@PathVariable("orderId") Integer orderId,
                                            @Validated @RequestBody BeerOrderDto beerOrderDto) {
        return beerOrderService.updateOrder(orderId, beerOrderDto)
                .map(orderDto -> new ResponseEntity<>(orderDto, HttpStatus.NO_CONTENT))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{orderId}")
    ResponseEntity<Void> deleteOrder(@PathVariable("orderId") Integer orderId) {
        if (beerOrderService.deleteOrder(orderId)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
