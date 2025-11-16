package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.AsignacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/asignaciones")
@RequiredArgsConstructor
public class AsignacionController {

    private final AsignacionService asignacionService;

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PostMapping("/{tramoId}/asignar")
    public ResponseEntity<Tramo> asignar(
            @PathVariable Long tramoId,
            @RequestParam String camionDominio,
            @RequestParam Long transportistaId) {

        Tramo tramo = asignacionService.asignarCamionYTransportista(tramoId, camionDominio, transportistaId);
        return ResponseEntity.ok(tramo);
    }

    @PreAuthorize(SecurityExpressions.TRANSPORTISTA_ONLY)
    @GetMapping("/{transportistaId}")
    public ResponseEntity<List<Tramo>> obtenerTramosDeTransportista(@PathVariable Long transportistaId) {
        return ResponseEntity.ok(asignacionService.obtenerTramosDeTransportista(transportistaId));
    }
}
