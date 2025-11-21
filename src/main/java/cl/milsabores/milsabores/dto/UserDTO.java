package cl.milsabores.milsabores.dto;

import lombok.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO implements Serializable {
    private Long id;
    private String nombre;
    private String email;
    private Integer edad;
    private String telefono;
    private String region;
    private String comuna;
    private boolean isAdmin;
}