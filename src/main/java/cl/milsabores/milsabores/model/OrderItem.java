package cl.milsabores.milsabores.model;

import lombok.*;

import java.math.BigDecimal;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

;
@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre duplicado en la orden (snapshot del nombre al momento de compra)
    @NotNull
    @Column(nullable = false)
    private String name;

    @NotNull
    @Column(nullable = false)
    private Integer qty;

    @NotNull
    @Column(nullable = false)
    private BigDecimal price;

    // subtotal no persistido (se puede calcular dinamicamente)
    @Transient
    public BigDecimal getSubtotal() {
        return price.multiply(BigDecimal.valueOf(qty));
    }

    // Relación con orden
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    @ToString.Exclude
    private OrderEntity order;

    // Relación con producto (opcional, referencia)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    @ToString.Exclude
    private Product product;
}