package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ubicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service.UbicacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ubicaciones")
public class UbicacionController {

    private final UbicacionService ubicacionService;

    public UbicacionController(UbicacionService ubicacionService) {
        this.ubicacionService = ubicacionService;
    }

    @GetMapping
    public List<Ubicacion> listar() {
        return ubicacionService.listarTodas();
    }

    @GetMapping("/{id}")
    public Ubicacion obtenerPorId(@PathVariable Long id) {
        return ubicacionService.obtenerPorId(id);
    }

    @PostMapping
    public Ubicacion crear(@RequestBody Ubicacion ubicacion) {
        return ubicacionService.guardar(ubicacion);
    }

    @PutMapping("/{id}")
    public Ubicacion actualizar(@PathVariable Long id, @RequestBody Ubicacion ubicacion) {
        ubicacion.setId(id);
        return ubicacionService.guardar(ubicacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        ubicacionService.eliminar(id);
    }

    // Endpoint opcional para completar coordenadas mediante Google Maps
    @PutMapping("/{id}/coordenadas")
    public Ubicacion actualizarCoordenadas(@PathVariable Long id) {
        Ubicacion ubicacion = ubicacionService.obtenerPorId(id);
        return ubicacionService.actualizarCoordenadas(ubicacion);
    }
}

