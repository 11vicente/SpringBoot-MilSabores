package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
@Schema(description = "Solicitud para crear una nueva orden")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderRequestDTO implements Serializable {
    @Schema(description = "Elementos que el usuario quiere comprar")
    private List<OrderItemDTO> items;
    private BigDecimal total;
    @Schema(example = "Favor dejar en conserjería", description = "Nota especial del cliente")
    private String note;
}