package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Transportista;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.TransportistaService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transportistas")
public class TransportistaController {
    private final TransportistaService service;
    public TransportistaController(TransportistaService service) { this.service = service; }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping
    public List<Transportista> listar() {
        return service.listarTodos();
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping("/{id}")
    public Transportista obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PostMapping
    public Transportista crear(@RequestBody Transportista t) {
        return service.guardar(t);
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PutMapping("/{id}")
    public Transportista actualizar(@PathVariable Long id, @RequestBody Transportista t) {
        t.setId(id); return service.guardar(t); }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
