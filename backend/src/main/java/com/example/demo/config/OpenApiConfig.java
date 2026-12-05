package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI usuariosApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de usuarios")
                        .description("API REST para crear, consultar, actualizar y eliminar usuarios")
                        .version("v1"));
    }
}
