package com.vehiculos.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehiculos.api.model.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long> {
}