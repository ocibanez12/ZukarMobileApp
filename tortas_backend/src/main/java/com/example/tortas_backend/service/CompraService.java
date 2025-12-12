package com.example.tortas_backend.service;


import java.util.List;

import com.example.tortas_backend.dto.CompraDTO;

public interface CompraService {

    CompraDTO crearCompra(CompraDTO compra);

    List<CompraDTO> listarCompras();

    CompraDTO buscarCompra(Long id);

    void eliminarCompra(Long id);
}
