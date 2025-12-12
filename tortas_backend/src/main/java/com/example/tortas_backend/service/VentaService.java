package com.example.tortas_backend.service;

import java.util.List;

import com.example.tortas_backend.dto.VentaDTO;
import com.example.tortas_backend.model.Venta;

public interface VentaService {
    Venta crearVenta(VentaDTO dto);
    List<Venta> listar();
    Venta obtenerPorId(Long id);
}
