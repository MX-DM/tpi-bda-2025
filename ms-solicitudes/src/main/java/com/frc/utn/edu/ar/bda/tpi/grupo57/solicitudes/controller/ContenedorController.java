package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ContenedorDetalleDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Contenedor;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.ContenedorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contenedor")
public class ContenedorController {

    private final ContenedorService contenedorService;

    public ContenedorController(ContenedorService contenedorService) {
        this.contenedorService = contenedorService;
    }

    @GetMapping
    public List<Contenedor> obtenerContenedores(){
        return contenedorService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContenedorDetalleDTO> obtenerContenedor(@PathVariable Long id) {
        return ResponseEntity.ok(contenedorService.obtenerContenedorConHistorial(id));
    }

    // No sé si esto debería estar. Porque el contenedor debería tener datos "inmutables".
    // Si yo a sus datos iniciales los uso para hacer cálculos de costos estimados,
    // y además los uso para la lógica de negocio (buscaren origen y llevar a destino)
    // no debería poder cambiar estos datos. Al menos no cuando el contenedor está en un estado que no lo permita.
    /*
    @PutMapping
    public Contenedor modificarContenedor(@RequestBody Contenedor contenedor){
        // Agregar restricciones por estado, si se desea agregar esa funcionalidad:
        // modificar datos hasta que se confirme.
        return contenedorService.modificarContenedor(contenedor);
    }
    */

}