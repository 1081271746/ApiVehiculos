package com.vehiculos.api.service;

import com.vehiculos.api.model.Servicio;
import com.vehiculos.api.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    public List<Servicio> listarTodos() {
        return servicioRepository.findAll();
    }

    public Servicio guardar(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    public Servicio obtenerPorId(Long id) {
        return servicioRepository.findById(id).orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
    }

    public void eliminar(Long id) {
        servicioRepository.deleteById(id);
    }
}
