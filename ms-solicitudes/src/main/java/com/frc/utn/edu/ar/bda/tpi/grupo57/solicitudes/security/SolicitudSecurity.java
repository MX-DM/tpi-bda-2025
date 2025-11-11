package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudCreacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Solicitud;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ClienteRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("solicitudSecurity")
@RequiredArgsConstructor
public class SolicitudSecurity {

    private final SolicitudRepository solicitudRepository;
    private final ClienteRepository clienteRepository;

    public boolean isOwner(Long solicitudId, Authentication authentication) {
        String keycloakId = SecurityUtils.extraerKeycloakId(authentication);

        Solicitud solicitud = solicitudRepository.findById(solicitudId).orElse(null);
        if (solicitud == null) {
            return false;
        }

        return solicitud.getCliente().getKeycloakId().equals(keycloakId);
    }

    public boolean puedeCrearSolicitud(SolicitudCreacionDTO dto, Authentication authentication) {
        String keycloakId = SecurityUtils.extraerKeycloakId(authentication);

        if (dto == null || dto.getCliente() == null)
            return false;

        // Caso 1: clienteId viene null → OK
        if (dto.getCliente().getClienteId() == null)
            return true;

        // Caso 2: clienteId pertenece efectivamente al usuario autenticado → OK
        return clienteRepository.findById(dto.getCliente().getClienteId())
                .map(c -> keycloakId.equals(c.getKeycloakId()))
                .orElse(false);
    }
}
