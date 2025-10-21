package com.trujo.propiedades.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.trujo.propiedades.models.Propiedad;
import com.trujo.propiedades.services.PropiedadService;

@RestController
@RequestMapping("/api/propiedades")
public class PropiedadController {

    private final PropiedadService service;

    public PropiedadController(PropiedadService service) { this.service = service; }

    @GetMapping
    public List<Propiedad> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Propiedad> getById(@PathVariable Long id) { return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PostMapping
    public ResponseEntity<Propiedad> create(@RequestBody Propiedad p) { return ResponseEntity.status(201).body(service.save(p)); }

    @PutMapping("/{id}")
    public ResponseEntity<Propiedad> update(@PathVariable Long id, @RequestBody Propiedad updated) { return service.updateById(id, updated).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.deleteById(id); return ResponseEntity.noContent().build(); }
}
