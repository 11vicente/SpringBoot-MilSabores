package cl.milsabores.milsabores.dto;

import lombok.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthRequestDTO implements Serializable {

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;
}