package guru.springframework.juniemvc.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeerOrderDto {

    private Integer id;
    private Integer version;

    @NotBlank(message = "Customer reference is required")
    private String customerRef;

    @NotNull(message = "Payment amount is required")
    @Positive(message = "Payment amount must be positive")
    private BigDecimal paymentAmount;

    private String status;

    private Set<BeerOrderLineDto> beerOrderLines;

    private LocalDateTime createdDate;
    private LocalDateTime updateDate;
}
