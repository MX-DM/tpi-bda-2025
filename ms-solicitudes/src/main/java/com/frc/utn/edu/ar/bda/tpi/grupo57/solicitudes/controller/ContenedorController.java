package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ContenedorDetalleDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Contenedor;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.ContenedorService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contenedor")
public class ContenedorController {

    private final ContenedorService contenedorService;

    public ContenedorController(ContenedorService contenedorService) {
        this.contenedorService = contenedorService;
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping
    public List<Contenedor> obtenerContenedores(){
        return contenedorService.obtenerTodos();
    }

    @PreAuthorize(SecurityExpressions.OPERADOR_OR_OWNER_CONTENEDOR)
    @GetMapping("/{id}")
    public ResponseEntity<ContenedorDetalleDTO> obtenerContenedor(@PathVariable Long id) {
        return ResponseEntity.ok(contenedorService.obtenerContenedorConHistorial(id));
    }

    @PreAuthorize(SecurityExpressions.OPERADOR_OR_OWNER_CONTENEDOR)
    @PutMapping("/{id}")
    public Contenedor modificarContenedor(@RequestBody Contenedor contenedor,  @PathVariable Long id) {
        // Agregar restricciones por estado, si se desea agregar esa funcionalidad:
        // modificar datos hasta que se confirme.
        return contenedorService.modificarContenedor(id, contenedor);
    }

}