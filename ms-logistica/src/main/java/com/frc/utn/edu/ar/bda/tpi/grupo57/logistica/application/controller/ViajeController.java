package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.ViajeService;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/viajes")
@RequiredArgsConstructor
public class ViajeController {

    private final ViajeService viajeService;

    @PreAuthorize(SecurityExpressions.TRANSPORTISTA_ONLY)
    @PostMapping("/{tramoId}/iniciar")
    public ResponseEntity<Tramo> iniciar(@PathVariable Long tramoId, Authentication authentication) {
        viajeService.puedeActualizarTramo(tramoId, authentication);
        return ResponseEntity.ok(viajeService.iniciarViaje(tramoId));
    }

    @PreAuthorize(SecurityExpressions.TRANSPORTISTA_ONLY)
    @PostMapping("/{tramoId}/finalizar")
    public ResponseEntity<Tramo> finalizar(@PathVariable Long tramoId) {

        return ResponseEntity.ok(viajeService.finalizarViaje(tramoId));
    }

}
