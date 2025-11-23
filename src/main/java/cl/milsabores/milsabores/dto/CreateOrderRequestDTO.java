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

    private List<OrderItemDTO> items;
    private BigDecimal total;
    private String note;
}