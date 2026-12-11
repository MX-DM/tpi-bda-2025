package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ContenedorDetalleDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ContenedorPendienteDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ContenedorPendienteFiltroDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Contenedor;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.AccesoNoAutorizado;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.repository.SolicitudRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.ClienteService;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.ContenedorService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/contenedor")
public class ContenedorController {

    private final ContenedorService contenedorService;
    private final SolicitudRepository solicitudRepository;
    private final ClienteService clienteService;

    public ContenedorController(ContenedorService contenedorService, SolicitudRepository solicitudRepository, ClienteService clienteService) {
        this.contenedorService = contenedorService;
        this.solicitudRepository = solicitudRepository;
        this.clienteService = clienteService;
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping
    public ResponseEntity<List<Contenedor>> obtenerContenedores(){
        return ResponseEntity.ok(contenedorService.obtenerTodos());
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @GetMapping("/{id}")
    public ResponseEntity<ContenedorDetalleDTO> obtenerContenedor(@PathVariable Long id, Authentication authentication) {
        contenedorService.isOwner(id, authentication);
        return ResponseEntity.ok(contenedorService.obtenerContenedorConHistorial(id));
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @PutMapping("/{id}")
    public ResponseEntity<Contenedor> modificarContenedor(@RequestBody Contenedor contenedor,  @PathVariable Long id, Authentication authentication) {
        contenedorService.isOwner(id, authentication);
        return ResponseEntity.ok(contenedorService.modificarContenedor(id, contenedor));
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping("/pendientes")
    public ResponseEntity<List<ContenedorPendienteDTO>> obtenerContenedoresPendientesDeEntrega(
            @RequestParam(required = false) List<String> estados,
            @RequestParam(required = false) Long clienteId,
            @RequestParam(required = false) Double pesoMin,
            @RequestParam(required = false) Double pesoMax,
            @RequestParam(required = false) Double volumenMin,
            @RequestParam(required = false) Double volumenMax
    ) {
        ContenedorPendienteFiltroDTO filtro = new ContenedorPendienteFiltroDTO();
        filtro.setEstados(estados == null ? null : Set.copyOf(estados));
        filtro.setClienteId(clienteId);
        filtro.setPesoMin(pesoMin);
        filtro.setPesoMax(pesoMax);
        filtro.setVolumenMin(volumenMin);
        filtro.setVolumenMax(volumenMax);

        List<ContenedorPendienteDTO> contenedores = contenedorService.obtenerContenedoresPendientesDeEntrega(filtro);
        return ResponseEntity.ok(contenedores);
    }

}