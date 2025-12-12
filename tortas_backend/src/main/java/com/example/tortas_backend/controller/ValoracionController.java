package com.example.tortas_backend.controller;

import org.springframework.web.bind.annotation.*;
import com.example.tortas_backend.dto.ValoracionDTO;
import com.example.tortas_backend.model.Valoracion;
import com.example.tortas_backend.service.ValoracionService;

import java.util.List;

@RestController
@RequestMapping("/api/valoraciones")
@CrossOrigin("*")
public class ValoracionController {

    private final ValoracionService valoracionService;

    public ValoracionController(ValoracionService valoracionService) {
        this.valoracionService = valoracionService;
    }

    @PostMapping
    public Valoracion crear(@RequestBody ValoracionDTO dto) {
        return valoracionService.crear(dto);
    }

    @GetMapping("/{id}")
    public Valoracion obtenerPorId(@PathVariable Long id) {
        return valoracionService.obtenerPorId(id);
    }

    @GetMapping
    public List<Valoracion> listar() {
        return valoracionService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        valoracionService.eliminar(id);
    }
}
