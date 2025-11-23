package cl.milsabores.milsabores;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import cl.milsabores.milsabores.model.User;
import cl.milsabores.milsabores.repository.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MilsaboresApplication {

	public static void main(String[] args) {
		SpringApplication.run(MilsaboresApplication.class, args);
	}




@Bean
CommandLineRunner initAdmin(UserRepository repo, PasswordEncoder passwordEncoder) {
    return args -> {
        String adminEmail = "admin@milsabores.cl";

        if (!repo.existsByEmail(adminEmail)) {
            User admin = User.builder()
                    .nombre("Administrador")
                    .email(adminEmail)
                    .password(passwordEncoder.encode("admin123"))  // ← AQUÍ EL ARREGLO
                    .IsAdmin(true)
                    .build();

            repo.save(admin);
            System.out.println("==== ADMIN DEFAULT CREADO ====");
            System.out.println("Email: " + adminEmail);
            System.out.println("Password: admin123");
        }
    };
}
}
