package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.client;


import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.CreacionRutaDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.UbicacionDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LogisticaApiClient {

    private final RestClient logisticaClient;

    public UbicacionDTO crearUbicacion(UbicacionDTO ubicacion) {
        return logisticaClient.post()
                .uri("/ubicaciones")
                .body(ubicacion)
                .retrieve()
                .body(UbicacionDTO.class);
    }

    /*
    Falta agregar que la consulta devuelva costos y tiempos estimados
    por lo que debo mandar también datos del contenedor
     */
    public CreacionRutaDTO crearRuta(Integer origenId, Integer destinoId, Double pesoKgContenedor, Double volumenM3Contenedor) {
        return logisticaClient.post()
                .uri("/rutas?origen={origenId}&destino={destinoId}&peso={pesoKgContenedor}&volumen={volumenM3Contenedor}", origenId, destinoId, pesoKgContenedor, volumenM3Contenedor)
                .retrieve()
                .body(CreacionRutaDTO.class);
    }
}
