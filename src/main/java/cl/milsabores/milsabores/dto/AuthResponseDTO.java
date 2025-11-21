package cl.milsabores.milsabores.dto;

import lombok.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO implements Serializable {
    private String accessToken;
    private String tokenType = "Bearer";
    private UserDTO user;
}