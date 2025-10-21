package com.trujo.propiedades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.trujo.propiedades.models.Pago;
import com.trujo.propiedades.repositories.IPagoRepository;

@Service
public class PagoService {

    private final IPagoRepository repo;

    public PagoService(IPagoRepository repo) {
        this.repo = repo;
    }

    public List<Pago> findAll() { return repo.findAll(); }
    public Optional<Pago> findById(Long id) { return repo.findById(id); }
    public Pago save(Pago p) { return repo.save(p); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public java.util.Optional<Pago> updateById(Long id, Pago updated) {
        return repo.findById(id).map(existing -> {
            updated.setId(id);
            return repo.save(updated);
        });
    }
}
