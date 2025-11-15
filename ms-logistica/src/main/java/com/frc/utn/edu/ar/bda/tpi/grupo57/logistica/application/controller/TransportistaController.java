package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Transportista;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.TransportistaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transportistas")
public class TransportistaController {
    private final TransportistaService service;
    public TransportistaController(TransportistaService service) { this.service = service; }

    @GetMapping
    public List<Transportista> listar() {
        return service.listarTodos(); }

    @GetMapping("/{id}")
    public Transportista obtener(@PathVariable Long id) {
        return service.obtener(id); }

    @PostMapping
    public Transportista crear(@RequestBody Transportista t) {
        return service.guardar(t); }

    @PutMapping("/{id}")
    public Transportista actualizar(@PathVariable Long id, @RequestBody Transportista t) {
        t.setId(id); return service.guardar(t); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id); }
}
