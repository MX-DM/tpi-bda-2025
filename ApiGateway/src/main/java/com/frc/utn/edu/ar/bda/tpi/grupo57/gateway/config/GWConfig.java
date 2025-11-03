package com.frc.utn.edu.ar.bda.tpi.grupo57.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class GWConfig {

    @Bean
    public RouteLocator configurarRutas(RouteLocatorBuilder builder,
                                        @Value("${ApiGateway.url-microservicio-solicitudes}") String uriSolicitudes,
                                        @Value("${ApiGateway.url-microservicio-logistica}") String uriLogistica) {
        return builder.routes()
                // Ruteo al Microservicio de Personas
                .route(p -> p.path("/api/solicitudes/**").uri(uriSolicitudes))
                // Ruteo al Microservicio de Entradas
                .route(p -> p.path("/api/logistica/**").uri(uriLogistica))
                .build();

    }

}

