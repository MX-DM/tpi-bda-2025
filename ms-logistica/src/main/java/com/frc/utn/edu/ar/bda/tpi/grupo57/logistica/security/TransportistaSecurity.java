package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.exception.AccesoNoAutorizado;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.exception.NotFoundException;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Transportista;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.TramoRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;

import java.util.Optional;

@AllArgsConstructor
public class TransportistaSecurity {
    private final TramoRepository tramoRepository;


    public boolean puedeActualizarTramo(Long tramoId, Authentication authentication) {
        Optional<Tramo> wrappedTramo =  tramoRepository.findById(tramoId);
        if(wrappedTramo.isEmpty()){
            throw new NotFoundException("Tramo no encontrado");
        }

        Tramo tramo = wrappedTramo.get();

        Transportista transportista = tramo.getTransportista();

        if(transportista == null){
            return false;
        }

        String keycloakId = SecurityUtils.extraerKeycloakId(authentication);

        if(keycloakId == null){
            return false;
        }

        return keycloakId.equals(transportista.getKeycloakId());
    }
}
