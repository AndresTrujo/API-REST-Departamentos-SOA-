package com.trujo.propiedades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.trujo.propiedades.models.Reservacion;
import com.trujo.propiedades.repositories.IReservacionRepository;

@Service
public class ReservacionService {

    private final IReservacionRepository repo;

    public ReservacionService(IReservacionRepository repo) {
        this.repo = repo;
    }

    public List<Reservacion> findAll() { return repo.findAll(); }
    public Optional<Reservacion> findById(Long id) { return repo.findById(id); }
    public Reservacion save(Reservacion r) { return repo.save(r); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public java.util.Optional<Reservacion> updateById(Long id, Reservacion updated) {
        return repo.findById(id).map(existing -> {
            updated.setId(id);
            return repo.save(updated);
        });
    }
}
