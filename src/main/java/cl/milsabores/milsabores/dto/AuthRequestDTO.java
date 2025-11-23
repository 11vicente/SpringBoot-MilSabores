package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "DTO para solicitar inicio de sesión")
public class AuthRequestDTO implements Serializable {

    @Email
    @NotBlank
    @Schema(example = "admin@milsabores.cl")
    private String email;
    @Schema(example = "admin123")
    @NotBlank
    private String password;
}