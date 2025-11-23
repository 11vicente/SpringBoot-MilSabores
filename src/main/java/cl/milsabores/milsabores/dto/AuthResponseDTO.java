package cl.milsabores.milsabores.dto;

import lombok.*;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Respuesta del servidor luego de un login exitoso")
public class AuthResponseDTO implements Serializable {
    @Schema(example = "eyJhbGciOiJIUzI1NiJ9...")
    private String accessToken;
    @Schema(example = "Bearer")
    private String tokenType = "Bearer";
    
    private UserDTO user;
}