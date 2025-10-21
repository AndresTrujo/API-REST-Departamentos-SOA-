package com.trujo.propiedades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.trujo.propiedades.models.Propiedad;
import com.trujo.propiedades.repositories.IPropiedadRepository;

@Service
public class PropiedadService {

    private final IPropiedadRepository repo;

    public PropiedadService(IPropiedadRepository repo) {
        this.repo = repo;
    }

    public List<Propiedad> findAll() { return repo.findAll(); }
    public Optional<Propiedad> findById(Long id) { return repo.findById(id); }
    public Propiedad save(Propiedad p) { return repo.save(p); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public java.util.Optional<Propiedad> updateById(Long id, Propiedad updated) {
        return repo.findById(id).map(existing -> {
            updated.setId(id);
            return repo.save(updated);
        });
    }
}
