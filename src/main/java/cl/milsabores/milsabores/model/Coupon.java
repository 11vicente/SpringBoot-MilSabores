package cl.milsabores.milsabores.model;
  
import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "coupons", indexes = {
        @Index(name = "idx_coupon_code", columnList = "code")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    // porcentaje (ej. 10 = 10%) o importe fijo dependiendo de tipo
    private BigDecimal percentage;

    private BigDecimal amount;

    private Instant validFrom;

    private Instant validTo;

    private boolean active = true;
}