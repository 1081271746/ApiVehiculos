package com.vehiculos.api.service;

import com.vehiculos.api.model.Orden;
import com.vehiculos.api.model.Pago;
import com.vehiculos.api.repository.OrdenRepository;
import com.vehiculos.api.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private OrdenRepository ordenRepository;

    public List<Pago> listarTodos() {
        return pagoRepository.findAll();
    }

    public Pago registrarPago(Pago pago) {
        if (pago.getOrden() == null || pago.getOrden().getId() == null) {
            throw new RuntimeException("El pago debe estar asociado a una orden.");
        }

        Orden orden = ordenRepository.findById(pago.getOrden().getId())
                .orElseThrow(() -> new RuntimeException("Orden no encontrada."));

        if (pago.getMonto() == null || pago.getMonto() <= 0) {
            throw new RuntimeException("El monto del pago debe ser mayor a cero.");
        }

        pago.setOrden(orden);
        pago.setFecha(LocalDateTime.now());

        return pagoRepository.save(pago);
    }
}
