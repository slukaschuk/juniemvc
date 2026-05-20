package guru.springframework.juniemvc.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import guru.springframework.juniemvc.entities.Beer;
import guru.springframework.juniemvc.models.BeerPatchDto;
import guru.springframework.juniemvc.repositories.BeerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class BeerControllerIT {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    BeerRepository beerRepository;

    @Autowired
    ObjectMapper objectMapper;

    Beer testBeer;

    @BeforeEach
    void setUp() {
        testBeer = Beer.builder()
                .beerName("Initial Beer")
                .beerStyle("IPA")
                .upc("123456")
                .price(new BigDecimal("12.99"))
                .quantityOnHand(100)
                .build();

        beerRepository.save(testBeer);
    }

    @Test
    void testPatchBeer() throws Exception {
        BeerPatchDto patchDto = BeerPatchDto.builder()
                .beerName("Patched Name")
                .build();

        mockMvc.perform(patch("/api/v1/beers/" + testBeer.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(patchDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.beerName", is("Patched Name")))
                .andExpect(jsonPath("$.beerStyle", is("IPA")));

        Beer updatedBeer = beerRepository.findById(testBeer.getId()).get();
        assertThat(updatedBeer.getBeerName()).isEqualTo("Patched Name");
        assertThat(updatedBeer.getBeerStyle()).isEqualTo("IPA");
    }

    @Test
    void testPatchBeerWithNulls() throws Exception {
        BeerPatchDto patchDto = BeerPatchDto.builder()
                .beerName(null)
                .price(null)
                .build();

        mockMvc.perform(patch("/api/v1/beers/" + testBeer.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(patchDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.beerName", is("Initial Beer")))
                .andExpect(jsonPath("$.price", is(12.99)));

        Beer updatedBeer = beerRepository.findById(testBeer.getId()).get();
        assertThat(updatedBeer.getBeerName()).isEqualTo("Initial Beer");
    }

    @Test
    void testPatchBeerNotFound() throws Exception {
        BeerPatchDto patchDto = BeerPatchDto.builder()
                .beerName("Patched Name")
                .build();

        mockMvc.perform(patch("/api/v1/beers/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(patchDto)))
                .andExpect(status().isNotFound());
    }
}
