package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tarifa;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.repository.TarifaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarifaService {
    private final TarifaRepository repo;
    public TarifaService(TarifaRepository repo) { this.repo = repo; }

    public List<Tarifa> listar() { return repo.findAll(); }
    public Tarifa obtener(Long id) { return repo.findById(id).orElseThrow(); }
    public Tarifa guardar(Tarifa tarifa) { return repo.save(tarifa); }
    public void eliminar(Long id) { repo.deleteById(id); }
}
