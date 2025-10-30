package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ciudad;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ubicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.repository.CiudadRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.repository.UbicacionRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UbicacionService {

    private final UbicacionRepository ubicacionRepository;
    private final CiudadRepository ciudadRepository;

    public UbicacionService(UbicacionRepository ubicacionRepository, CiudadRepository ciudadRepository) {
        this.ubicacionRepository = ubicacionRepository;
        this.ciudadRepository = ciudadRepository;
    }

    public List<Ubicacion> listarTodas() {
        return ubicacionRepository.findAll();
    }

    public Ubicacion obtenerPorId(Long id) {
        return ubicacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ubicación no encontrada con id: " + id));
    }

    public Ubicacion guardar(Ubicacion ubicacion) {
        if (ubicacion.getCiudad() == null || ubicacion.getCiudad().getId() == null) {
            throw new IllegalArgumentException("La ubicación debe tener una ciudad válida asignada.");
        }

        // Validar que la ciudad exista antes de guardar
        Ciudad ciudad = ciudadRepository.findById(ubicacion.getCiudad().getId())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada con id: " + ubicacion.getCiudad().getId()));

        ubicacion.setCiudad(ciudad);
        return ubicacionRepository.save(ubicacion);
    }

    public void eliminar(Long id) {
        ubicacionRepository.deleteById(id);
    }

    /**
     * Método preparado para futura integración con Google Maps.
     * Ejemplo: completar latitud/longitud a partir de la dirección textual.
     */
    public Ubicacion actualizarCoordenadas(Ubicacion ubicacion) {
        // TODO: Integrar con Google Geocoding API
        return ubicacionRepository.save(ubicacion);
    }
}

