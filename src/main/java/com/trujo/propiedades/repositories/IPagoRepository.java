package com.trujo.propiedades.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.trujo.propiedades.models.Pago;

@Repository
public interface IPagoRepository extends JpaRepository<Pago, Long> {
}
