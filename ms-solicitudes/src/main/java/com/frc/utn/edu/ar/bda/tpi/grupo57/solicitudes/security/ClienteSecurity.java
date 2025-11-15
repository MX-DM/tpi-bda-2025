package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
public class ClienteSecurity {

    private final ClienteRepository clienteRepository;

    public boolean isOwner(Long clienteId, Authentication authentication) {

        String keycloakId = SecurityUtils.extraerKeycloakId(authentication);
        System.out.println("Cliente ID:" + clienteId);
        System.out.println("KeycloakID en security client: " + keycloakId);
        return clienteRepository.findById(clienteId)
                .map(c -> keycloakId.equals(c.getKeycloakId()))
                .orElse(false);
    }
}

