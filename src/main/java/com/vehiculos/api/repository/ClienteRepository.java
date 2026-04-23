package com.vehiculos.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehiculos.api.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}