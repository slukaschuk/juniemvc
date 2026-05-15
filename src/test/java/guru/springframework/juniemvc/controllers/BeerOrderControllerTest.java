package guru.springframework.juniemvc.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import guru.springframework.juniemvc.models.BeerOrderDto;
import guru.springframework.juniemvc.services.BeerOrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BeerOrderController.class)
class BeerOrderControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockBean
    BeerOrderService beerOrderService;

    BeerOrderDto testOrder;

    @BeforeEach
    void setUp() {
        testOrder = BeerOrderDto.builder()
                .id(1)
                .customerRef("Test Customer")
                .paymentAmount(new BigDecimal("50.00"))
                .status("NEW")
                .build();
    }

    @Test
    void listOrders() throws Exception {
        given(beerOrderService.listOrders()).willReturn(Collections.singletonList(testOrder));

        mockMvc.perform(get("/api/v1/beer-orders")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].customerRef", is("Test Customer")));
    }

    @Test
    void getOrderById() throws Exception {
        given(beerOrderService.getOrderById(1)).willReturn(Optional.of(testOrder));

        mockMvc.perform(get("/api/v1/beer-orders/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerRef", is("Test Customer")));
    }

    @Test
    void saveNewOrder() throws Exception {
        given(beerOrderService.saveNewOrder(any())).willReturn(testOrder);

        mockMvc.perform(post("/api/v1/beer-orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testOrder)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)));
    }

    @Test
    void deleteOrder() throws Exception {
        given(beerOrderService.deleteOrder(1)).willReturn(true);

        mockMvc.perform(delete("/api/v1/beer-orders/1"))
                .andExpect(status().isNoContent());
    }
}
