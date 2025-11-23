package cl.milsabores.milsabores;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Pastelería Mil Sabores")
                        .version("1.0.0")
                        .description("Documentación oficial de la API REST para la plataforma de ventas de Pastelería Mil Sabores.\n\nIncluye autenticación JWT, gestión de usuarios, productos, pedidos y tracking.")
                        .contact(new Contact()
                                .name("Pastelería Mil Sabores")
                                .email("soporte@milsabores.cl")
                                .url("https://milsabores.cl")
                        )
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")
                        )
                );
    }
}
