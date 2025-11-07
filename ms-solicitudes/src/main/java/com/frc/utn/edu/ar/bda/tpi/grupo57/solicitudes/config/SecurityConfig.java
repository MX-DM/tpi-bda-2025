package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)  // desactiva CSRF (solo para pruebas)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()  // deja pasar todas las peticiones
                )
                .httpBasic(Customizer.withDefaults()); // no requerido, pero útil si activás auth básica

        return http.build();
    }
}