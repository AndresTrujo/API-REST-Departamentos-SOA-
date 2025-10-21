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

import com.trujo.propiedades.models.PropiedadImagen;
import com.trujo.propiedades.services.PropiedadImagenService;

@RestController
@RequestMapping("/api/propiedad-imagenes")
public class PropiedadImagenController {

    private final PropiedadImagenService service;

    public PropiedadImagenController(PropiedadImagenService service) { this.service = service; }

    @GetMapping
    public List<PropiedadImagen> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<PropiedadImagen> getById(@PathVariable Long id) { return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PostMapping
    public ResponseEntity<PropiedadImagen> create(@RequestBody PropiedadImagen p) { return ResponseEntity.status(201).body(service.save(p)); }

    @PutMapping("/{id}")
    public ResponseEntity<PropiedadImagen> update(@PathVariable Long id, @RequestBody PropiedadImagen updated) { return service.updateById(id, updated).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.deleteById(id); return ResponseEntity.noContent().build(); }
}
