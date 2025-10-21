package com.trujo.propiedades.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.trujo.propiedades.models.Reservacion;

@Repository
public interface IReservacionRepository extends JpaRepository<Reservacion, Long> {
}
