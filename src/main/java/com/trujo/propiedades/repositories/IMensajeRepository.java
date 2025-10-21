package com.trujo.propiedades.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.trujo.propiedades.models.Mensaje;

@Repository
public interface IMensajeRepository extends JpaRepository<Mensaje, Long> {
}
