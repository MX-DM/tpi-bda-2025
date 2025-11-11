package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.*;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.RoutePlannerService;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.CamionRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.TramoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rutas")
public class RutasController {

    private final RoutePlannerService routePlannerService;
    private final TramoRepository tramoRepository;
    private final CamionRepository camionRepository;

    public RutasController(RoutePlannerService routePlannerService,
                           TramoRepository tramoRepository,
                           CamionRepository camionRepository) {
        this.routePlannerService = routePlannerService;
        this.tramoRepository = tramoRepository;
        this.camionRepository = camionRepository;
    }

    @PostMapping("/generate")
    public GenerateRouteResponse generarRuta(@RequestBody GenerateRouteRequest req) {
        Ruta ruta = routePlannerService.generarRutaConTramos(req);

        GenerateRouteResponse res = new GenerateRouteResponse();
        res.idRuta = ruta.getId();
        res.distanciaTotalKm = ruta.getDistanciaTotalKm();
        res.tiempoEstimadoTotalMinutos = ruta.getTiempoEstimadoTotalMinutos();
        res.costoEstimadoTotal = ruta.getCostoEstimadoTotal();
        res.tramos = ruta.getTramos().stream().map(this::toResumen).collect(Collectors.toList());
        return res;
    }

    @PostMapping("/tramos/{id}/assign-truck")
    public TramoResumenDTO asignarCamion(@PathVariable Long id, @RequestBody AssignTruckRequest req) {
        Tramo tramo = tramoRepository.findById(id).orElseThrow(() -> new RuntimeException("Tramo no encontrado"));
        Camion camion = camionRepository.findById(req.patenteCamion).orElseThrow(() -> new RuntimeException("Camion no encontrado"));

        tramo.setCamion(camion);
        tramoRepository.save(tramo);
        return toResumen(tramo);
    }

    private TramoResumenDTO toResumen(Tramo t) {
        TramoResumenDTO dto = new TramoResumenDTO();
        dto.idTramo = t.getId();
        dto.tipoTramo = t.getTipoTramo() != null ? t.getTipoTramo().name() : null;
        dto.origenId = t.getOrigen() != null ? t.getOrigen().getId() : null;
        dto.destinoId = t.getDestino() != null ? t.getDestino().getId() : null;
        dto.distanciaKm = t.getDistanciaKm();
        dto.tiempoEstimadoMinutos = t.getTiempoEstimadoMinutos();
        dto.estadiaDias = t.getEstadiaDias();
        dto.costoEstimado = t.getCostoEstimado();
        return dto;
    }
}

