package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Camion;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.repository.CamionRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CamionService {

    private final CamionRepository camionRepository;

    public CamionService(CamionRepository camionRepository) {
        this.camionRepository = camionRepository;
    }

    public List<Camion> listarTodos() {
        return camionRepository.findAll();
    }

    public Camion obtenerPorDominio(String dominio) {
        return camionRepository.findById(dominio)
                .orElseThrow(() -> new EntityNotFoundException("Camión no encontrado con dominio: " + dominio));
    }

    public Camion guardar(Camion camion) {
        return camionRepository.save(camion);
    }

    public void eliminar(String dominio) {
        camionRepository.deleteById(dominio);
    }
}