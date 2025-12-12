package com.example.tortas_backend.controller;

import org.springframework.web.bind.annotation.*;

import com.example.tortas_backend.dto.CarritoCompraDTO;
import com.example.tortas_backend.service.CarritoCompraService;

import java.util.List;

@RestController
@RequestMapping("/api/carritos")
@CrossOrigin("*")
public class CarritoCompraController {

    private final CarritoCompraService service;

    public CarritoCompraController(CarritoCompraService service) {
        this.service = service;
    }

    @PostMapping
    public CarritoCompraDTO crear(@RequestBody CarritoCompraDTO dto) {
        return service.crearCarrito(dto);
    }

    @GetMapping
    public List<CarritoCompraDTO> listar() {
        return service.listarCarritos();
    }

    @GetMapping("/{id}")
    public CarritoCompraDTO buscar(@PathVariable Long id) {
        return service.buscarCarrito(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminarCarrito(id);
    }
}

