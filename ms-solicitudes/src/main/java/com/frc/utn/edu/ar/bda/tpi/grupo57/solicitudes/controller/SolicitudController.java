package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudCreacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Solicitud;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.SolicitudService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @GetMapping("/cliente/{id}")
    public ResponseEntity<List<SolicitudDTO>> getSolicitudesDeCliente(@PathVariable Long id) {
        List<SolicitudDTO> solicitudes = solicitudService.listarSolicitudes(Optional.of(id), Optional.empty());
        return ResponseEntity.ok(solicitudes);
    }

    @PostMapping
    public ResponseEntity<SolicitudDTO> crearSolicitud(@RequestBody SolicitudCreacionDTO solicitud) {
        SolicitudDTO dto = solicitudService.crearSolicitud(solicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerSolicitud(@PathVariable Long id) {
        return ResponseEntity.ok(solicitudService.obtenerSolicitudDetallada(id));
    }

}
