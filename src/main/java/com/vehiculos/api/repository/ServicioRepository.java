package com.vehiculos.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehiculos.api.model.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {
}