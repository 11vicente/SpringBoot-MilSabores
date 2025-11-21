package cl.milsabores.milsabores.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO implements Serializable {
    private Long id;
    private Instant date;
    private String status;
    private BigDecimal total;
    private String note;
    private List<OrderItemDTO> items;
    private List<AttachmentDTO> attachments;
    private Long userId;
    private String userName;
    private String userEmail;
}