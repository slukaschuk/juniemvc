package guru.springframework.juniemvc.models;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO for PATCH request for Beer
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeerPatchDto {

    @Size(min = 1)
    private String beerName;

    private String beerStyle;

    private String description;

    private String upc;

    @PositiveOrZero(message = "Quantity on hand must be zero or positive")
    private Integer quantityOnHand;

    @Positive(message = "Price must be positive")
    private BigDecimal price;
}
