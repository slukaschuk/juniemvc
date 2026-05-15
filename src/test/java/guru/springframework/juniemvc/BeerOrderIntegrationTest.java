package guru.springframework.juniemvc;

import guru.springframework.juniemvc.models.BeerOrderDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BeerOrderIntegrationTest {

    @Autowired
    TestRestTemplate restTemplate;

    @Test
    void testCreateOrder() {
        BeerOrderDto beerOrderDto = BeerOrderDto.builder()
                .customerRef("Integration Test Customer")
                .paymentAmount(new BigDecimal("123.45"))
                .status("NEW")
                .build();

        ResponseEntity<BeerOrderDto> response = restTemplate.postForEntity("/api/v1/beer-orders", beerOrderDto, BeerOrderDto.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getCustomerRef()).isEqualTo("Integration Test Customer");
    }
}
