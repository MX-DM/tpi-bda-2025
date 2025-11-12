package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Camion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.CamionRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.CamionService;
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

    @GetMapping
    public List<Camion> listar() {
        return camionService.listarTodos();
    }

    @GetMapping("/{dominio}")
    public Camion obtenerPorDominio(@PathVariable String dominio) {
        return camionService.obtenerPorDominio(dominio);
    }

    @GetMapping("/disponibles")
    public List<Camion> listarDisponibles() {
        return camionRepository.findByDisponibleTrue();
    }

    @GetMapping("/ocupados")
    public List<Camion> listarOcupados() {
        return camionRepository.findByDisponibleFalse();
    }


    @PostMapping
    public Camion crear(@RequestBody Camion camion) {
        return camionService.guardar(camion);
    }

    @PutMapping("/{dominio}")
    public Camion actualizar(@PathVariable String dominio, @RequestBody Camion camion) {
        camion.setDominio(dominio);
        return camionService.guardar(camion);
    }

    @DeleteMapping("/{dominio}")
    public void eliminar(@PathVariable String dominio) {
        camionService.eliminar(dominio);
    }


}

