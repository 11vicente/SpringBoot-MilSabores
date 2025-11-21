package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemDTO implements Serializable {

    private Long productId;

    @NotNull
    private String name;

    @NotNull
    @Min(1)
    private Integer qty;

    @NotNull
    private BigDecimal price;
}