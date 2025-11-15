package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.UbicacionDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ciudad;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.TipoUbicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Ubicacion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.CiudadRepository;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.UbicacionRepository;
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

    public List<Ubicacion> buscarPorTipoUbicacion(TipoUbicacion tipoUbicacion) {
        return ubicacionRepository.findByTipoUbicacion(tipoUbicacion);

    }

    public List<Ubicacion> obtenerOrigenYDestino(Long origenId, Long destinoId) {
        Ubicacion origen = obtenerPorId(origenId);
        Ubicacion destino = obtenerPorId(destinoId);
        return List.of(origen, destino);
    }

    public Ubicacion actualizar(Long id, UbicacionDTO dto) {
        Ubicacion ubicacion = obtenerPorId(id);
        if (dto.getDireccion() != null)
            ubicacion.setDireccion(dto.getDireccion());
        if (dto.getLatitud() != null)
            ubicacion.setLatitud(Double.parseDouble(dto.getLatitud()));
        if (dto.getLongitud() != null)
            ubicacion.setLongitud(Double.parseDouble(dto.getLongitud()));
        return ubicacionRepository.save(ubicacion);
    }



}

