package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Cliente;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Solicitud;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ClienteRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ContenedorRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("contenedorSecurity")
@RequiredArgsConstructor
public class ContenedorSecurity {

    private final SolicitudRepository solicitudRepository;
    private final ClienteRepository clienteRepository;

    public boolean isOwner(Long contenedorId, Authentication authentication) {
        String keycloakId = SecurityUtils.extraerKeycloakId(authentication);

        Solicitud solicitud = solicitudRepository.findByContenedorContenedorId(contenedorId);
        if (solicitud == null) {
            return false;
        }

        Cliente cliente = solicitud.getCliente();

        return cliente.getKeycloakId().equals(keycloakId);
    }
}

