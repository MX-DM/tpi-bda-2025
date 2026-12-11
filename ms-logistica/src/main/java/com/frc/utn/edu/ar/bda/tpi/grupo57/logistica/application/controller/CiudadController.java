package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ciudad;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.CiudadService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ciudades")
public class CiudadController {

    private final CiudadService ciudadService;

    public CiudadController(CiudadService ciudadService) {
        this.ciudadService = ciudadService;
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping
    public List<Ciudad> listar() {
        return ciudadService.listarTodas();
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping("/{id}")
    public Ciudad obtenerPorId(@PathVariable Long id) {
        return ciudadService.obtenerPorId(id);
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PostMapping
    public Ciudad crear(@RequestBody Ciudad ciudad) {
        return ciudadService.guardar(ciudad);
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PutMapping("/{id}")
    public Ciudad actualizar(@PathVariable Long id, @RequestBody Ciudad ciudad) {
        ciudad.setId(id);
        return ciudadService.guardar(ciudad);
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        ciudadService.eliminar(id);
    }
}

