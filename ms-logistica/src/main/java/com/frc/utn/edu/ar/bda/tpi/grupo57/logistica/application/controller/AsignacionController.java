package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.AsignacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/asignaciones")
@RequiredArgsConstructor
public class AsignacionController {

    private final AsignacionService asignacionService;

    @PostMapping("/{tramoId}/asignar")
    public ResponseEntity<Tramo> asignar(
            @PathVariable Long tramoId,
            @RequestParam String camionDominio,
            @RequestParam Long transportistaId) {

        Tramo tramo = asignacionService.asignarCamionYTransportista(tramoId, camionDominio, transportistaId);
        return ResponseEntity.ok(tramo);
    }
}
