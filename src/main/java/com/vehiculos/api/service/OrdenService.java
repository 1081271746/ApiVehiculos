package com.vehiculos.api.service;

import com.vehiculos.api.model.EstadoOrden;
import com.vehiculos.api.model.Orden;
import com.vehiculos.api.model.Servicio;
import com.vehiculos.api.model.Vehiculo;
import com.vehiculos.api.repository.OrdenRepository;
import com.vehiculos.api.repository.ServicioRepository;
import com.vehiculos.api.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrdenService {

    @Autowired
    private OrdenRepository ordenRepository;

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Autowired
    private ServicioRepository servicioRepository;

    public List<Orden> listarTodas() {
        return ordenRepository.findAll();
    }

    public Orden crearOrden(Orden orden) {
        // Validar vehículo
        if (orden.getVehiculo() == null || orden.getVehiculo().getId() == null) {
            throw new RuntimeException("Debe especificar un vehículo válido.");
        }

        Vehiculo vehiculo = vehiculoRepository.findById(orden.getVehiculo().getId())
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado."));

        // Validar servicios
        if (orden.getServicios() == null || orden.getServicios().isEmpty()) {
            throw new RuntimeException("La orden debe tener al menos un servicio.");
        }

        List<Servicio> serviciosPersistidos = new ArrayList<>();
        double total = 0;

        for (Servicio s : orden.getServicios()) {
            Servicio servicio = servicioRepository.findById(s.getId())
                    .orElseThrow(() -> new RuntimeException("Servicio con ID " + s.getId() + " no encontrado."));
            
            // Validar que el servicio coincida con el tipo de vehículo si aplica
            if (servicio.getTipoVehiculo() != null && !servicio.getTipoVehiculo().equalsIgnoreCase(vehiculo.getTipo())) {
                throw new RuntimeException("El servicio '" + servicio.getNombre() + "' es solo para vehículos tipo " + servicio.getTipoVehiculo());
            }
            
            serviciosPersistidos.add(servicio);
            total += servicio.getPrecio();
        }

        orden.setVehiculo(vehiculo);
        orden.setServicios(serviciosPersistidos);
        orden.setTotal(total);
        orden.setEstado(EstadoOrden.REGISTRADA);
        orden.setFecha(LocalDateTime.now());

        return ordenRepository.save(orden);
    }

    public Orden cambiarEstado(Long id, EstadoOrden nuevoEstado) {
        Orden orden = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada."));
        orden.setEstado(nuevoEstado);
        return ordenRepository.save(orden);
    }

    public Orden obtenerDetalle(Long id) {
        return ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada."));
    }
}
