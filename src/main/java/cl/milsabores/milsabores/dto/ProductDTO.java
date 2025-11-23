package cl.milsabores.milsabores.dto;

import lombok.*;
import java.math.BigDecimal;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO implements Serializable {
    
    private Long id;
    private String title;
    private String description;
    private String img;
    private BigDecimal price;
    private Integer stock;
    private boolean offer;
    private String category;
}