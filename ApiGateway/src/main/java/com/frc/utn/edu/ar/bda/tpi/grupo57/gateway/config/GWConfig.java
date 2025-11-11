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
                                        @Value("${ApiGateway.url-microservicio-logistica}") String uriLogistica,
                                        @Value("${ApiGateway.url-keycloak}") String uriKeycloak) {
        return builder.routes()
                // Solicitudes
                .route(p -> p.path("/api/solicitudes/**").uri(uriSolicitudes))
                // Logística
                .route(p -> p.path("/api/logistica/**").uri(uriLogistica))
                // Keycloak (login, token, jwks, logout, etc.)
                .route(p -> p.path("/auth/**").uri(uriKeycloak))
                .build();
    }

}

