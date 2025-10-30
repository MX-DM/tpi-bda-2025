package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Transportista;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.repository.TransportistaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransportistaService {
    private final TransportistaRepository repo;

    public TransportistaService(TransportistaRepository repo) {
        this.repo = repo;
    }

    public List<Transportista> listarTodos() { return repo.findAll(); }
    public Transportista obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transportista no encontrado"));
    }
    public Transportista guardar(Transportista t) { return repo.save(t); }
    public void eliminar(Long id) { repo.deleteById(id); }
}

