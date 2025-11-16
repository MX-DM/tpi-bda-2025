package com.frc.utn.edu.ar.bda.tpi.grupo57.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class GatewaySecurityConfig {

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String issuerUri;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers(
                                "/api/solicitudes/v3/api-docs/**",
                                "/api/solicitudes/swagger-ui.html",
                                "/api/solicitudes/swagger-ui/**"
                        ).permitAll()
                        .pathMatchers(
                                "/api/logistica/v3/api-docs/**",
                                "/api/logistica/swagger-ui.html",
                                "/api/logistica/swagger-ui/**"
                        ).permitAll()
                        // Health y errores públicos
                        .pathMatchers(HttpMethod.GET, "/actuator/health", "/error").permitAll()
                        // Peticiones hacia Keycloak (login, tokens, certs)
                        .pathMatchers("/auth/**").permitAll()
                        // Todo lo demás requiere autenticación
                        .pathMatchers("/api/**").authenticated()
                        .anyExchange().permitAll()
                )
                // Valida tokens JWT emitidos por Keycloak
                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt -> jwt.jwkSetUri(issuerUri + "/protocol/openid-connect/certs"))
                );

        return http.build();
    }
}
