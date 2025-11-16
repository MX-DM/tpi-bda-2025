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


    // Hay que mejorar el metodo para que puedas crear un deposito y una de cliente. Al DTO le falta enviar costoEstadia.
    public Ubicacion guardar(UbicacionDTO ubicacion) {
        if (ubicacion.getIdCiudad() == null) {
            throw new IllegalArgumentException("La ubicación debe tener una ciudad válida asignada.");
        }

        // Validar que la ciudad exista antes de guardar
        Ciudad ciudad = ciudadRepository.findById(ubicacion.getIdCiudad())
                    .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada con id: " + ubicacion.getIdCiudad()));

        Ubicacion nueva = new Ubicacion(null, ubicacion.getDireccion(), ciudad,
                Double.parseDouble(ubicacion.getLatitud()), Double.parseDouble(ubicacion.getLongitud()), null,
                TipoUbicacion.CLIENTE, null);

        return ubicacionRepository.save(nueva);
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

