package com.vehiculos.api.controller;

import com.vehiculos.api.model.Pago;
import com.vehiculos.api.service.PagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @GetMapping
    public List<Pago> listar() {
        return pagoService.listarTodos();
    }

    @PostMapping
    public Pago registrar(@RequestBody Pago pago) {
        return pagoService.registrarPago(pago);
    }
}
