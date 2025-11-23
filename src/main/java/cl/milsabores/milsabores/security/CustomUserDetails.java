package cl.milsabores.milsabores.security;

import cl.milsabores.milsabores.model.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Getter
public class CustomUserDetails implements UserDetails {
    private final Long id;
    private final String email;
    private final String password;
    private final String nombre;
    private final boolean IsAdmin;

    public CustomUserDetails(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.nombre = user.getNombre();
        this.IsAdmin = user.getIsAdmin();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Puedes mapear roles aquí si implementas Role/Authority.
        return java.util.Collections.emptyList();
    }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getUsername() { return email; }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }
}