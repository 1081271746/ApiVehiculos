package com.vehiculos.api.service;

import com.vehiculos.api.model.Cliente;
import com.vehiculos.api.model.Vehiculo;
import com.vehiculos.api.repository.ClienteRepository;
import com.vehiculos.api.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Vehiculo> listarTodos() {
        return vehiculoRepository.findAll();
    }

    public Vehiculo guardar(Vehiculo vehiculo) {
        if (vehiculo.getCliente() == null || vehiculo.getCliente().getId() == null) {
            throw new RuntimeException("Debe especificar un cliente válido.");
        }

        Cliente cliente = clienteRepository.findById(vehiculo.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado."));

        vehiculo.setCliente(cliente);
        return vehiculoRepository.save(vehiculo);
    }

    public Vehiculo obtenerPorId(Long id) {
        return vehiculoRepository.findById(id).orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
    }
}
