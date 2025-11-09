package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudCreacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudCreadaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudProgramadaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.SolicitudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/solicitud")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @GetMapping("/cliente/{id}")
    public ResponseEntity<List<SolicitudCreadaDTO>> getSolicitudesDeCliente(@PathVariable Long id) {
        List<SolicitudCreadaDTO> solicitudes = solicitudService.listarSolicitudes(Optional.of(id), Optional.empty());
        return ResponseEntity.ok(solicitudes);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SolicitudCreadaDTO> modificarSolicitudEnBorrador(@RequestBody SolicitudCreacionDTO solicitud, @PathVariable Long id) {
        SolicitudCreadaDTO dto = solicitudService.modificarSolicitudEnBorrador(solicitud, id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<SolicitudCreadaDTO> crearSolicitud(@RequestBody SolicitudCreacionDTO solicitud) {
        System.out.println(solicitud);
        SolicitudCreadaDTO dto = solicitudService.crearSolicitud(solicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PostMapping("/{id}")
    public ResponseEntity<SolicitudProgramadaDTO> programarSolicitud(@PathVariable Long id) {
        SolicitudProgramadaDTO dto = solicitudService.programarSolicitud(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerSolicitud(@PathVariable Long id) {
        return ResponseEntity.ok(solicitudService.obtenerSolicitudDetallada(id));
    }

}
