package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderRequestDTO implements Serializable {

    @NotEmpty(message = "La orden debe contener al menos un item")
    private List<OrderItemDTO> items;

    @NotNull
    private BigDecimal total;

    // dirección / nota / teléfono
    private String note;
}