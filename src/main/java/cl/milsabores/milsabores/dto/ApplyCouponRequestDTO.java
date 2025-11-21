package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplyCouponRequestDTO implements Serializable {
    @NotBlank
    private String code;

    @NotNull
    private BigDecimal subtotal;
}