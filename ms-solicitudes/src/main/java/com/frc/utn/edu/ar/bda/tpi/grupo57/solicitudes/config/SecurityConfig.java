package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;

import java.util.*;
import java.util.stream.Collectors;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                        // Salud / público
                        .requestMatchers("/actuator/health", "/error").permitAll()

                        // CLIENTE: registro y consulta propia
                        .requestMatchers(HttpMethod.POST, "/cliente").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.PUT, "/cliente").hasRole("CLIENTE")

                        // OPERADOR: gestión de clientes
                        .requestMatchers(HttpMethod.GET, "/cliente/**").hasAnyRole("OPERADOR", "ADMIN")

                        // SOLICITUDES
                        .requestMatchers(HttpMethod.POST, "/solicitud").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.PATCH, "/solicitud/**").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.POST, "/solicitud/*/programar").hasAnyRole("OPERADOR", "ADMIN", "CLIENTE")

                        // Actualizaciones logísticas
                        .requestMatchers("/solicitud/en-transito/**",
                                "/solicitud/entregada/**",
                                "/solicitud/cancelada/**",
                                "/solicitud/contenedor-en-deposito/**",
                                "/solicitud/contenedor-en-transito/**")
                        .hasAnyRole("OPERADOR", "ADMIN", "INTERNO")

                        // Contenedores
                        .requestMatchers("/contenedor/**").hasAnyRole("OPERADOR", "ADMIN")

                        // Listar solicitudes / ver detalle
                        .requestMatchers(HttpMethod.GET, "/solicitud/**").hasAnyRole("CLIENTE", "OPERADOR", "ADMIN", "INTERNO")

                        // Todo lo demás: autenticado
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter()))
                );

        return http.build();
    }

    /**
     * Convierte los roles del JWT de Keycloak (realm_access.roles) a authorities de Spring.
     */
    @Bean
    public Converter<Jwt, ? extends AbstractAuthenticationToken> jwtAuthenticationConverter() {
        return jwt -> {
            // Roles de usuario (realm_access)
            Map<String, Object> realmAccess = jwt.getClaim("realm_access");
            List<String> realmRoles = Optional.ofNullable(realmAccess)
                    .map(ra -> (List<String>) ra.get("roles"))
                    .orElse(Collections.emptyList());

            // Roles de cliente (resource_access)
            Map<String, Object> resourceAccess = jwt.getClaim("resource_access");
            List<String> clientRoles = resourceAccess != null
                    ? resourceAccess.values().stream()
                    .filter(Map.class::isInstance)
                    .map(Map.class::cast)
                    .filter(m -> m.containsKey("roles"))
                    .flatMap(m -> ((List<String>) m.get("roles")).stream())
                    .toList()
                    : Collections.emptyList();

            // Combinar ambos
            Set<String> allRoles = new HashSet<>();
            allRoles.addAll(realmRoles);
            allRoles.addAll(clientRoles);

            Collection<GrantedAuthority> authorities = allRoles.stream()
                    .map(role -> "ROLE_" + role.toUpperCase())
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toSet());

            return new JwtAuthenticationToken(jwt, authorities, jwt.getSubject());
        };
    }
}
