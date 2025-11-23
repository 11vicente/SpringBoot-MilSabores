package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "DTO usado para registrar un nuevo usuario")
public class UserCreateDTO implements Serializable {

    @NotBlank
    @Schema(example = "Carlos Peña")
    private String nombre;

    @Email
    @NotBlank   
    @Schema(example = "carlos.pena@example.com")
    private String email;

    @NotBlank
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    @Schema(example = "password123")
    private String password;

    
}