package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.config;

import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.*;
import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {
    @Bean
    OpenAPI apiInfo() {
        return new OpenAPI().info(new Info()
                .title("BDA – Microservicio Solicitudes")
                .description("API de gestión de solicitudes y contenedores")
                .version("v1.0")
                .contact(new Contact().name("Grupo 57").email("devs@grupo57.bda")));
    }
}
