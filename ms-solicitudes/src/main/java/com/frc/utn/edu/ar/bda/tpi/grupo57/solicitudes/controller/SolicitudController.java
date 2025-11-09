package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudCreacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudCreadaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudDetalladaDTO;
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

    @PostMapping("/{id}/programar")
    public ResponseEntity<SolicitudDetalladaDTO> programarSolicitud(@PathVariable Long id) {
        SolicitudDetalladaDTO dto = solicitudService.programarSolicitud(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    // Estas próximas 5 actualizaciones de los estados de solicitudes también actualiza al contenedor
    @PostMapping("/en-transito/{rutaId}")
    public ResponseEntity<Void> enTransitoSolicitud(@PathVariable Long rutaId) {
        solicitudService.enTransitoSolicitud(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/entregada/{rutaId}")
    public ResponseEntity<Void> entregarSolicitud(@PathVariable Long rutaId) {
        solicitudService.entregarSolicitud(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/cancelada/{rutaId}")
    public ResponseEntity<Void> cancelarSolicitud(@PathVariable Long rutaId) {
        solicitudService.cancelarSolicitud(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudCreadaDTO> obtenerSolicitud(@PathVariable Long id) {
        return ResponseEntity.ok(solicitudService.obtenerSolicitudDetallada(id));
    }

    /*
        CONTENEDOR
    */

    @PostMapping("/contenedor-en-deposito/{rutaId}")
    public ResponseEntity<Void> contenedorDeSolicitudEnDeposito(@PathVariable Long rutaId) {
        solicitudService.contenedorDeSolicitudEnDeposito(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/contenedor-en-transito/{rutaId}")
    public ResponseEntity<Void> contenedorDeSolicitudEnTransito(@PathVariable Long rutaId) {
        solicitudService.contenedorDeSolicitudEnTransito(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}
