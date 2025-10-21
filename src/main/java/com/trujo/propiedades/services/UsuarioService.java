package com.trujo.propiedades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.trujo.propiedades.models.Usuario;
import com.trujo.propiedades.repositories.IUsuarioRepository;

@Service
public class UsuarioService {

    private final IUsuarioRepository repo;

    public UsuarioService(IUsuarioRepository repo) {
        this.repo = repo;
    }

    public List<Usuario> findAll() { return repo.findAll(); }
    public Optional<Usuario> findById(Long id) { return repo.findById(id); }
    public Usuario save(Usuario u) { return repo.save(u); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public java.util.Optional<Usuario> updateById(Long id, Usuario updated) {
        return repo.findById(id).map(existing -> {
            updated.setId(id);
            return repo.save(updated);
        });
    }
}
