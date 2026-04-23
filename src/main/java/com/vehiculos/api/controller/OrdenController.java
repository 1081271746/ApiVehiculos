package com.vehiculos.api.controller;

import com.vehiculos.api.model.EstadoOrden;
import com.vehiculos.api.model.Orden;
import com.vehiculos.api.service.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordenes")
public class OrdenController {

    @Autowired
    private OrdenService ordenService;

    @GetMapping
    public List<Orden> obtenerOrdenes() {
        return ordenService.listarTodas();
    }

    @PostMapping
    public Orden crearOrden(@RequestBody Orden orden) {
        return ordenService.crearOrden(orden);
    }

    @GetMapping("/{id}")
    public Orden obtenerDetalle(@PathVariable Long id) {
        return ordenService.obtenerDetalle(id);
    }

    @PatchMapping("/{id}/estado")
    public Orden cambiarEstado(@PathVariable Long id, @RequestParam EstadoOrden estado) {
        return ordenService.cambiarEstado(id, estado);
    }
}