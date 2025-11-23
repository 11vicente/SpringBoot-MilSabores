package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Elemento individual dentro de una orden de compra")
public class OrderItemDTO implements Serializable {
     @Schema(description = "ID del producto comprado", example = "5")
    private Long productId;
        @Schema(description = "Nombre del producto comprado", example = "Torta Selva Negra")
    private String name;
      @Schema(description = "Cantidad comprada", example = "1")
    private Integer qty;
    @Schema(description = "Precio unitario", example = "14990")
    private BigDecimal price;
}