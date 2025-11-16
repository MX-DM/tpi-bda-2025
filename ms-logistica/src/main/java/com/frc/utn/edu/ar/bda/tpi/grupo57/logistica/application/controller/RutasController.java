package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.mapper.RutaMapper;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.mapper.UbicacionMapper;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.RoutePlannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/rutas")
@RequiredArgsConstructor
public class RutasController {

    private final RoutePlannerService routePlannerService;

    @PostMapping
    @PreAuthorize(SecurityExpressions.INTERNO_ONLY)
    public CreacionRutaDTO crearRuta(@RequestParam("origen") Long origenId,
                                     @RequestParam("destino") Long destinoId,
                                     @RequestParam(value = "peso", required = false) Double pesoKg,
                                     @RequestParam(value = "volumen", required = false) Double volumenM3) {
        System.out.println("IMPACTA ACÁ EN CREACION");
        GenerateRouteRequest req = new GenerateRouteRequest();
        req.origenId = origenId;
        req.destinoId = destinoId;
        req.pesoKg = pesoKg;
        req.volumenM3 = volumenM3;

        Ruta ruta = routePlannerService.generarRutaConTramos(req);

        return new CreacionRutaDTO(
                RutaMapper.toDto(ruta),
                ruta.getTiempoEstimadoTotalMinutos(),
                ruta.getCostoEstimadoTotal() != null ? ruta.getCostoEstimadoTotal().doubleValue() : 0.0
        );
    }

    @PreAuthorize(SecurityExpressions.INTERNO_OR_ADMIN_OR_OPERADOR)
    @GetMapping("/{id}")
    public RutaDTO obtenerRuta(@PathVariable Long id) {
        System.out.println("IMPACTA ACÁ EN GET");

        Ruta ruta = routePlannerService.obtenerRutaPorId(id);
        return RutaMapper.toDto(ruta);
    }

    @PreAuthorize(SecurityExpressions.INTERNO_OR_ADMIN_OR_OPERADOR)
    @GetMapping("/{id}/ubicacion")
    public UbicacionDTO obtenerUbicacionRuta(@PathVariable Long id) {
        Ubicacion ubicacion = routePlannerService.obtenerUbicacionActual(id);
        return UbicacionMapper.toDto(ubicacion);
    }
}

