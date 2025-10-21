package com.trujo.propiedades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.trujo.propiedades.models.PropiedadImagen;
import com.trujo.propiedades.repositories.IPropiedadImagenRepository;

@Service
public class PropiedadImagenService {

    private final IPropiedadImagenRepository repo;

    public PropiedadImagenService(IPropiedadImagenRepository repo) {
        this.repo = repo;
    }

    public List<PropiedadImagen> findAll() { return repo.findAll(); }
    public Optional<PropiedadImagen> findById(Long id) { return repo.findById(id); }
    public PropiedadImagen save(PropiedadImagen p) { return repo.save(p); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public java.util.Optional<PropiedadImagen> updateById(Long id, PropiedadImagen updated) {
        return repo.findById(id).map(existing -> {
            updated.setId(id);
            return repo.save(updated);
        });
    }
}
