package cl.milsabores.milsabores.model;

import lombok.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.Index;
import jakarta.persistence.*;

@Entity
@Table(name = "orders", indexes = {
        @Index(name = "idx_orders_date", columnList = "date"),
        @Index(name = "idx_orders_status", columnList = "status")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // fecha de creación; usar Instant para timestamps
    @Column(nullable = false)
    private Instant date;

    // estado: pendiente, procesando, enviado, completado, cancelado ...
    @Column(length = 50)
    private String status;

    // total de la orden
    @NotNull
    @Column(nullable = false)
    private BigDecimal total;

    // nota / dirección / instrucciones
    @Column(length = 2000)
    private String note;

    // Relación hacia usuario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @ToString.Exclude
    private User user;

    // Items de la orden
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();

    // Adjuntos (imagenes, pdfs, etc.)
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Attachment> attachments = new ArrayList<>();

    // Convenience helpers
    @PrePersist
    public void prePersist() {
        if (date == null) date = Instant.now();
        if (status == null) status = "pendiente";
    }

    public void addItem(OrderItem item) {
        item.setOrder(this);
        this.items.add(item);
    }

    public void removeItem(OrderItem item) {
        item.setOrder(null);
        this.items.remove(item);
    }

    public void addAttachment(Attachment a) {
        a.setOrder(this);
        this.attachments.add(a);
    }

    public void removeAttachment(Attachment a) {
        a.setOrder(null);
        this.attachments.remove(a);
    }
}