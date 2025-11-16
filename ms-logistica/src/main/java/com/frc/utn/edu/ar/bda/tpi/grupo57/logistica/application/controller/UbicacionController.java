package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.UbicacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.mapper.UbicacionMapper;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.TipoUbicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ubicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.UbicacionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ubicaciones")
public class UbicacionController {

    private final UbicacionService ubicacionService;

    public UbicacionController(UbicacionService ubicacionService) {
        this.ubicacionService = ubicacionService;
    }

    /**
     * Endpoint usado por ms-solicitudes para obtener ubicaciones de origen y destino.
     * Si no se especifican, devuelve todas.
     */
    @PreAuthorize(SecurityExpressions.INTERNO_OR_ADMIN_OR_OPERADOR)
    @GetMapping
    public List<UbicacionDTO> listarUbicaciones(
            @RequestParam(required = false) Long origen,
            @RequestParam(required = false) Long destino,
            @RequestParam(required = false) TipoUbicacion tipo
    ) {
        List<Ubicacion> ubicaciones;

        if (origen != null && destino != null) {
            ubicaciones = ubicacionService.obtenerOrigenYDestino(origen, destino);
        } else {
            if (tipo != null) {
                ubicaciones = ubicacionService.buscarPorTipoUbicacion(tipo);
            } else {
                ubicaciones = ubicacionService.listarTodas();
            }
        }

        return ubicaciones.stream()
                .map(UbicacionMapper::toDto)
                .collect(Collectors.toList());
    }

    @PreAuthorize(SecurityExpressions.INTERNO_OR_ADMIN_OR_OPERADOR)
    @PostMapping
    public UbicacionDTO crearUbicacion(@RequestBody UbicacionDTO dto) {
        Ubicacion ubicacion = UbicacionMapper.toEntity(dto);
        Ubicacion guardada = ubicacionService.guardar(ubicacion);
        return UbicacionMapper.toDto(guardada);
    }

    @PreAuthorize(SecurityExpressions.INTERNO_OR_ADMIN_OR_OPERADOR)
    @PutMapping("/{id}")
    public UbicacionDTO modificarUbicacion(@PathVariable Long id, @RequestBody UbicacionDTO dto) {
        return UbicacionMapper.toDto(ubicacionService.actualizar(id, dto));
    }

}
