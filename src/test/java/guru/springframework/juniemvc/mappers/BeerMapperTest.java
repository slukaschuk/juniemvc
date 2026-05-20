package guru.springframework.juniemvc.mappers;

import guru.springframework.juniemvc.entities.Beer;
import guru.springframework.juniemvc.models.BeerPatchDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BeerMapperTest {

    @Autowired
    BeerMapper beerMapper;

    @Test
    void patchBeerFromDto() {
        Beer beer = Beer.builder()
                .beerName("Original Name")
                .beerStyle("Original Style")
                .price(BigDecimal.TEN)
                .quantityOnHand(10)
                .build();

        BeerPatchDto patchDto = BeerPatchDto.builder()
                .beerName("Patched Name")
                .build();

        beerMapper.patchBeerFromDto(patchDto, beer);

        assertThat(beer.getBeerName()).isEqualTo("Patched Name");
        assertThat(beer.getBeerStyle()).isEqualTo("Original Style");
        assertThat(beer.getPrice()).isEqualTo(BigDecimal.TEN);
        assertThat(beer.getQuantityOnHand()).isEqualTo(10);
    }

    @Test
    void patchBeerFromDtoWithNulls() {
        Beer beer = Beer.builder()
                .beerName("Original Name")
                .beerStyle("Original Style")
                .price(BigDecimal.TEN)
                .quantityOnHand(10)
                .build();

        BeerPatchDto patchDto = BeerPatchDto.builder()
                .beerName(null)
                .beerStyle(null)
                .price(null)
                .quantityOnHand(null)
                .build();

        beerMapper.patchBeerFromDto(patchDto, beer);

        assertThat(beer.getBeerName()).isEqualTo("Original Name");
        assertThat(beer.getBeerStyle()).isEqualTo("Original Style");
        assertThat(beer.getPrice()).isEqualByComparingTo(BigDecimal.TEN);
        assertThat(beer.getQuantityOnHand()).isEqualTo(10);
    }
}
