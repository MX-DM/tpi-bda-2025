package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.mapper;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.UbicacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ubicacion;

public class UbicacionMapper {

    public static UbicacionDTO toDto(Ubicacion ubicacion) {
        UbicacionDTO dto = new UbicacionDTO();
        dto.setUbicacionId(ubicacion.getId());
        dto.setDireccion(ubicacion.getDireccion());
        dto.setLatitud(ubicacion.getLatitud() != null ? ubicacion.getLatitud().toString() : null);
        dto.setLongitud(ubicacion.getLongitud() != null ? ubicacion.getLongitud().toString() : null);
        dto.setTipoUbicacion(ubicacion.getTipoUbicacion() != null ? ubicacion.getTipoUbicacion().toString() : null);
        dto.setIdCiudad(ubicacion.getCiudad().getId());
        return dto;
    }

}
