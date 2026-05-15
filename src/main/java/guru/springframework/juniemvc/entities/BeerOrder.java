package guru.springframework.juniemvc.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
public class BeerOrder extends BaseEntity {

    private String customerRef;
    private BigDecimal paymentAmount;
    private String status;

    @OneToMany(mappedBy = "beerOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @Builder.Default
    private Set<BeerOrderLine> beerOrderLines = new HashSet<>();

    public void addBeerOrderLine(BeerOrderLine line) {
        if (this.beerOrderLines == null) {
            this.beerOrderLines = new HashSet<>();
        }
        this.beerOrderLines.add(line);
        line.setBeerOrder(this);
    }

    public void removeBeerOrderLine(BeerOrderLine line) {
        this.beerOrderLines.remove(line);
        line.setBeerOrder(null);
    }
}
