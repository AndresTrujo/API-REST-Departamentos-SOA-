package com.trujo.propiedades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.trujo.propiedades.models.Resena;
import com.trujo.propiedades.repositories.IResenaRepository;

@Service
public class ResenaService {

    private final IResenaRepository repo;

    public ResenaService(IResenaRepository repo) {
        this.repo = repo;
    }

    public List<Resena> findAll() { return repo.findAll(); }
    public Optional<Resena> findById(Long id) { return repo.findById(id); }
    public Resena save(Resena r) { return repo.save(r); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public java.util.Optional<Resena> updateById(Long id, Resena updated) {
        return repo.findById(id).map(existing -> {
            updated.setId(id);
            return repo.save(updated);
        });
    }
}
