package com.vehiculos.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehiculos.api.model.Orden;

public interface OrdenRepository extends JpaRepository<Orden, Long> {
}