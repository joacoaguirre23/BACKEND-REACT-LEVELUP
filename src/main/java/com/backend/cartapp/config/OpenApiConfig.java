package com.backend.cartapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration

public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API Carrito de Compras Level Up Gamer")
                .version("1.0")
                .description("Documentación de la API del proyecto Level Up Gamer React + Spring Boot")
                .contact(new Contact()
                    .name("Freddy Sepúlveda")
                    .email("freddy@example.com")
                )
            );
    }
}
