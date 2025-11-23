package cl.milsabores.milsabores.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserAdminUpdateDTO {
    private String nombre;
    private String email;
    private Boolean isAdmin; // null = no cambiar
}
