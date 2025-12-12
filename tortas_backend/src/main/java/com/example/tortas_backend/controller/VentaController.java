package com.example.tortas_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tortas_backend.dto.VentaDTO;
import com.example.tortas_backend.model.Venta;
import com.example.tortas_backend.service.VentaService;
import com.example.tortas_backend.util.SecurityUtil;

@RestController
@RequestMapping("/api/ventas")
@CrossOrigin("*")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @PostMapping
    public ResponseEntity<Venta> crear(@RequestBody VentaDTO dto) {
        return ResponseEntity.ok(ventaService.crearVenta(dto));
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        // Solo administradores pueden ver todas las ventas
        if (!SecurityUtil.isAdmin()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Acceso denegado: se requiere rol de administrador");
        }
        return ResponseEntity.ok(ventaService.listar());
    }

    @GetMapping("/{id}")
    public Venta obtener(@PathVariable Long id) {
        return ventaService.obtenerPorId(id);
    }
}
