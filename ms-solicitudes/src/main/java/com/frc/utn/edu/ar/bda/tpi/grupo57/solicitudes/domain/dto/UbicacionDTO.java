package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UbicacionDTO {
    private Long ubicacionId;
    private String direccion;
    private String latitud;
    private String longitud;
    private String tipoUbicacion;
    private Long idCiudad;
}
