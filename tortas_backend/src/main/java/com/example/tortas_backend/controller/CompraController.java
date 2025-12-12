package com.example.tortas_backend.controller;

import org.springframework.web.bind.annotation.*;

import com.example.tortas_backend.dto.CompraDTO;
import com.example.tortas_backend.service.CompraService;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@CrossOrigin("*")
public class CompraController {

    private final CompraService service;

    public CompraController(CompraService service) {
        this.service = service;
    }

    @PostMapping
    public CompraDTO crear(@RequestBody CompraDTO dto) {
        return service.crearCompra(dto);
    }

    @GetMapping
    public List<CompraDTO> listar() {
        return service.listarCompras();
    }

    @GetMapping("/{id}")
    public CompraDTO buscar(@PathVariable Long id) {
        return service.buscarCompra(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminarCompra(id);
    }
}

