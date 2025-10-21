package com.trujo.propiedades.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.trujo.propiedades.models.PropiedadImagen;

@Repository
public interface IPropiedadImagenRepository extends JpaRepository<PropiedadImagen, Long> {
}
