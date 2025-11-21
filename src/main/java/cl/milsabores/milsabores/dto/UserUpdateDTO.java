package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateDTO implements Serializable {
    private String nombre;
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;
    private Integer edad;
    private String telefono;
    private String region;
    private String comuna;
}