package com.trujo.propiedades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.trujo.propiedades.models.Mensaje;
import com.trujo.propiedades.repositories.IMensajeRepository;

@Service
public class MensajeService {

    private final IMensajeRepository repo;

    public MensajeService(IMensajeRepository repo) {
        this.repo = repo;
    }

    public List<Mensaje> findAll() { return repo.findAll(); }
    public Optional<Mensaje> findById(Long id) { return repo.findById(id); }
    public Mensaje save(Mensaje m) { return repo.save(m); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public java.util.Optional<Mensaje> updateById(Long id, Mensaje updated) {
        return repo.findById(id).map(existing -> {
            updated.setId(id);
            return repo.save(updated);
        });
    }
}
