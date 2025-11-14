package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.EntregaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudCreacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudCreadaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.SolicitudDetalladaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.SolicitudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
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

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @GetMapping("/cliente/{id}")
    public ResponseEntity<List<SolicitudCreadaDTO>> getSolicitudesDeCliente(@PathVariable Long id, Authentication authentication) {
        solicitudService.isOwner(id, authentication);
        List<SolicitudCreadaDTO> solicitudes = solicitudService.listarSolicitudes(Optional.of(id), Optional.empty());
        return ResponseEntity.ok(solicitudes);
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @PatchMapping("/{id}")
    public ResponseEntity<SolicitudCreadaDTO> modificarSolicitudEnBorrador(@RequestBody SolicitudCreacionDTO solicitud, @PathVariable Long id, Authentication authentication) {
        solicitudService.isOwner(id, authentication);
        SolicitudCreadaDTO dto = solicitudService.modificarSolicitudEnBorrador(solicitud, id);
        return ResponseEntity.ok(dto);
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @PostMapping
    public ResponseEntity<SolicitudCreadaDTO> crearSolicitud(@RequestBody SolicitudCreacionDTO solicitud, Authentication authentication) {
        solicitudService.puedeCrearSolicitud(solicitud, authentication);
        SolicitudCreadaDTO dto = solicitudService.crearSolicitud(solicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @PostMapping("/{id}/programar")
    public ResponseEntity<SolicitudDetalladaDTO> programarSolicitud(@PathVariable Long id, Authentication authentication) {
        solicitudService.isOwner(id, authentication);
        SolicitudDetalladaDTO dto = solicitudService.programarSolicitud(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    // Estas próximas actualizaciones de los estados de solicitudes también actualiza al contenedor
    @PreAuthorize(SecurityExpressions.INTERNO_ONLY)
    @PostMapping("/en-transito/{rutaId}")
    public ResponseEntity<Void> enTransitoSolicitud(@PathVariable Long rutaId) {
        solicitudService.enTransitoSolicitud(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize(SecurityExpressions.INTERNO_ONLY)
    @PostMapping("/entregada/{rutaId}")
    public ResponseEntity<Void> entregarSolicitud(@PathVariable Long rutaId, @RequestBody EntregaDTO entrega) {
        solicitudService.entregarSolicitud(rutaId, entrega);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize(SecurityExpressions.INTERNO_ONLY)
    @PostMapping("/cancelada/{rutaId}")
    public ResponseEntity<Void> cancelarSolicitud(@PathVariable Long rutaId) {
        solicitudService.cancelarSolicitud(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @GetMapping("/{id}")
    public ResponseEntity<SolicitudCreadaDTO> obtenerSolicitud(@PathVariable Long id, Authentication authentication) {
        solicitudService.isOwner(id, authentication);
        return ResponseEntity.ok(solicitudService.obtenerSolicitudDetallada(id));
    }

    /*
        CONTENEDOR
    */
    @PreAuthorize(SecurityExpressions.INTERNO_ONLY)
    @PostMapping("/contenedor-en-deposito/{rutaId}")
    public ResponseEntity<Void> contenedorDeSolicitudEnDeposito(@PathVariable Long rutaId) {
        solicitudService.contenedorDeSolicitudEnDeposito(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize(SecurityExpressions.INTERNO_ONLY)
    @PostMapping("/contenedor-en-transito/{rutaId}")
    public ResponseEntity<Void> contenedorDeSolicitudEnTransito(@PathVariable Long rutaId) {
        solicitudService.contenedorDeSolicitudEnTransito(rutaId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}
