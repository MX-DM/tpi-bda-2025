package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Camion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.CamionRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.CamionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/camiones")
public class CamionController {

    private final CamionService camionService;
    private final CamionRepository camionRepository;

    public CamionController(CamionService camionService,  CamionRepository camionRepository) {
        this.camionService = camionService;
        this.camionRepository = camionRepository;
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping
    public List<Camion> listar() {
        return camionService.listarTodos();
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping("/{dominio}")
    public Camion obtenerPorDominio(@PathVariable String dominio) {
        return camionService.obtenerPorDominio(dominio);
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping("/disponibles")
    public List<Camion> listarDisponibles() {
        return camionRepository.findByDisponibleTrue();
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping("/ocupados")
    public List<Camion> listarOcupados() {
        return camionRepository.findByDisponibleFalse();
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PostMapping
    public Camion crear(@RequestBody Camion camion) {
        return camionService.guardar(camion);
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PutMapping("/{dominio}")
    public Camion actualizar(@PathVariable String dominio, @RequestBody Camion camion) {
        camion.setDominio(dominio);
        return camionService.guardar(camion);
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @DeleteMapping("/{dominio}")
    public void eliminar(@PathVariable String dominio) {
        camionService.eliminar(dominio);
    }


}

