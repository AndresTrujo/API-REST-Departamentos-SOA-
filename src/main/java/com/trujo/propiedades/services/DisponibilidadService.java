package com.trujo.propiedades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.trujo.propiedades.models.Disponibilidad;
import com.trujo.propiedades.repositories.IDisponibilidadRepository;

@Service
public class DisponibilidadService {

    private final IDisponibilidadRepository repo;

    public DisponibilidadService(IDisponibilidadRepository repo) {
        this.repo = repo;
    }

    public List<Disponibilidad> findAll() { return repo.findAll(); }
    public Optional<Disponibilidad> findById(Long id) { return repo.findById(id); }
    public Disponibilidad save(Disponibilidad d) { return repo.save(d); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public java.util.Optional<Disponibilidad> updateById(Long id, Disponibilidad updated) {
        return repo.findById(id).map(existing -> {
            updated.setId(id);
            return repo.save(updated);
        });
    }
}
