package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.ViajeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/viajes")
@RequiredArgsConstructor
public class ViajeController {

    private final ViajeService viajeService;

    @PostMapping("/{tramoId}/iniciar")
    public ResponseEntity<Tramo> iniciar(@PathVariable Long tramoId) {
        return ResponseEntity.ok(viajeService.iniciarViaje(tramoId));
    }

    @PostMapping("/{tramoId}/finalizar")
    public ResponseEntity<Tramo> finalizar(@PathVariable Long tramoId) {
        return ResponseEntity.ok(viajeService.finalizarViaje(tramoId));
    }
}
