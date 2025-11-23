package cl.milsabores.milsabores.model;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import lombok.Data;
import jakarta.persistence.*;
@Schema(description = "Producto disponible para la venta en la pastelería")
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Schema(description = "ID del producto", example = "5")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


     @Schema(description = "Nombre del producto", example = "Torta Selva Negra")
    @NotBlank
    @Column(nullable = false)
    private String title;


      @Schema(description = "Descripción breve del producto", example = "Deliciosa torta con chocolate y cerezas")
    @Column(length = 2000)
    private String description;



     @Schema(description = "URL de imagen", example = "https://milsabores.cl/img/selva-negra.jpg")
    // ruta relativa o URL a la imagen
    private String img;


    @Schema(description = "Precio del producto", example = "14990")
    @NotNull
    @Column(nullable = false)
    private BigDecimal price;

    @Schema(description = "Indica el estado del stock", example = "22")
    // stock opcional
    private Integer stock;


    @Schema(description = "Categoría del producto", example = "tortas")
    private boolean offer;

    
    @Schema(description = "Indica si está en oferta", example = "true")
    private String category;

}