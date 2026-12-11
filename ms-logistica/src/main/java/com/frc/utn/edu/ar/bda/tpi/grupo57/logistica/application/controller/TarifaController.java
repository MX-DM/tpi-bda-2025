package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tarifa;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.TarifaService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarifas")
public class TarifaController {
    private final TarifaService service;
    public TarifaController(TarifaService service) { this.service = service; }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR_OR_CLIENTE)
    @GetMapping
    public List<Tarifa> listar() { return service.listar(); }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping("/{id}")
    public Tarifa obtener(@PathVariable Long id) { return service.obtener(id); }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PostMapping
    public Tarifa crear(@RequestBody Tarifa tarifa) { return service.guardar(tarifa); }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @PutMapping("/{id}")
    public Tarifa actualizar(@PathVariable Long id, @RequestBody Tarifa tarifa) {
        tarifa.setId(id); return service.guardar(tarifa); }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}
