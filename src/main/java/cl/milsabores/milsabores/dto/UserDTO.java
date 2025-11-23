package cl.milsabores.milsabores.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "DTO que representa un usuario")
public class UserDTO {
    @Schema(example = "1")
    private Long id;
    @Schema(example = "Carlos Peña")
    private String nombre;
    @Schema(example = "carlos.pena@example.com")
    private String email;
    @Schema(example = "false")
    private Boolean isAdmin;
}
