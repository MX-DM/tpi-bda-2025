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
        return dto;
    }

    public static Ubicacion toEntity(UbicacionDTO dto) {
        Ubicacion ubicacion = new Ubicacion();
        ubicacion.setId(dto.getUbicacionId());
        ubicacion.setDireccion(dto.getDireccion());
        if (dto.getLatitud() != null) {
            ubicacion.setLatitud(Double.parseDouble(dto.getLatitud()));
        }
        if (dto.getLongitud() != null) {
            ubicacion.setLongitud(Double.parseDouble(dto.getLongitud()));
        }
        // tipoUbicacion y ciudad se asignan en el service si corresponde
        return ubicacion;
    }
}
