package com.example.tortas_backend.controller;

import org.springframework.web.bind.annotation.*;

import com.example.tortas_backend.dto.ComunaDTO;
import com.example.tortas_backend.dto.ComunaResponse;
import com.example.tortas_backend.service.ComunaService;

import java.util.List;

@RestController
@RequestMapping("/api/comunas")
@CrossOrigin("*")
public class ComunaController {

    private final ComunaService comunaService;

    public ComunaController(ComunaService comunaService) {
        this.comunaService = comunaService;
    }

    @GetMapping
    public List<ComunaResponse> getAll() {
        return comunaService.getAll();
    }

    @PostMapping
    public ComunaResponse createComuna(@RequestBody ComunaDTO dto) {
        return comunaService.create(dto);
    }
}
