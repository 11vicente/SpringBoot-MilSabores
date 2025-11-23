package cl.milsabores.milsabores.model;

import lombok.*;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;



@Schema(description = "Entidad que representa a un usuario del sistema")
@Entity
@Table(name = "users", indexes = {
        @Index(name = "idx_users_email", columnList = "email")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Schema(description = "ID único del usuario", example = "12")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(description = "Nombre completo", example = "María López")
    @NotBlank
    @Column(nullable = false)
    private String nombre;
    
    @Schema(description = "Correo electrónico", example = "maria@example.com")
    @Email
    @NotBlank
    @Column(nullable = false, unique = true)
    private String email;

    @Schema(description = "Contraseña encriptada (BCrypt)", example = "$2a$10$hash...")
    @NotBlank
    @Column(nullable = false)
    private String password;
    @Schema(description = "Indica si el usuario es administrador", example = "false")
    @Column(nullable = false)
    private Boolean IsAdmin = false;

    // Relación con órdenes (boletas)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<OrderEntity> orders = new ArrayList<>();
    public Boolean getIsAdmin() { return IsAdmin; }
    public void setIsAdmin(Boolean isAdmin) { this.IsAdmin = isAdmin; }
public boolean isAdmin() {
    return Boolean.TRUE.equals(this.IsAdmin);
}
    
}

