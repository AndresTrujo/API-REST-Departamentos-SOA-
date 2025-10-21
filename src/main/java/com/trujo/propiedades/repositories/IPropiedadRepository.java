package com.trujo.propiedades.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.trujo.propiedades.models.Propiedad;

@Repository
public interface IPropiedadRepository extends JpaRepository<Propiedad, Long> {
}
