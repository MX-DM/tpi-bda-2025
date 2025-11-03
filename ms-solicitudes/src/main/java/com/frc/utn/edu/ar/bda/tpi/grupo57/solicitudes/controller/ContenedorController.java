package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Contenedor;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.ContenedorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contenedor")
public class ContenedorController {

    ContenedorService contenedorService;

    public  ContenedorController(ContenedorService contenedorService) {
        this.contenedorService = contenedorService;
    }

    @GetMapping
    public List<Contenedor> obtenerContenedores(){
        return contenedorService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Contenedor obtenerContenedorPorId(@PathVariable Long id){
        return contenedorService.obtenerPorId(id);
    }

    @PutMapping
    public Contenedor modificarContenedor(@RequestBody Contenedor contenedor){
        return contenedorService.modificarContenedor(contenedor);
    }

}