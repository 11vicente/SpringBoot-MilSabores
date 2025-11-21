package cl.milsabores.milsabores.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CouponDTO implements Serializable {
    private Long id;
    private String code;
    private BigDecimal percentage;
    private BigDecimal amount;
    private Instant validFrom;
    private Instant validTo;
    private boolean active;
}