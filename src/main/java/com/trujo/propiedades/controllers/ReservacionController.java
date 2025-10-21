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

import com.trujo.propiedades.models.Reservacion;
import com.trujo.propiedades.services.ReservacionService;

@RestController
@RequestMapping("/api/reservaciones")
public class ReservacionController {

    private final ReservacionService service;

    public ReservacionController(ReservacionService service) { this.service = service; }

    @GetMapping
    public List<Reservacion> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Reservacion> getById(@PathVariable Long id) { return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PostMapping
    public ResponseEntity<Reservacion> create(@RequestBody Reservacion r) { return ResponseEntity.status(201).body(service.save(r)); }

    @PutMapping("/{id}")
    public ResponseEntity<Reservacion> update(@PathVariable Long id, @RequestBody Reservacion updated) { return service.updateById(id, updated).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.deleteById(id); return ResponseEntity.noContent().build(); }
}
