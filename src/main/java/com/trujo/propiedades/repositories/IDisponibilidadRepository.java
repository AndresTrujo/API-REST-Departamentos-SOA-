package com.trujo.propiedades.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.trujo.propiedades.models.Disponibilidad;

@Repository
public interface IDisponibilidadRepository extends JpaRepository<Disponibilidad, Long> {
}
