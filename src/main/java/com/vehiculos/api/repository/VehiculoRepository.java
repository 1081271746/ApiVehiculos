package com.vehiculos.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehiculos.api.model.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
}