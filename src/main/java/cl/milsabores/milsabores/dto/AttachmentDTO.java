package cl.milsabores.milsabores.dto;

import lombok.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttachmentDTO implements Serializable {
    private Long id;
    private String url;
    private String name;
}