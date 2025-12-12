package com.example.tortas_backend.service;

import java.util.List;

import com.example.tortas_backend.dto.CarritoCompraDTO;

public interface CarritoCompraService {

    CarritoCompraDTO crearCarrito(CarritoCompraDTO carrito);

    List<CarritoCompraDTO> listarCarritos();

    CarritoCompraDTO buscarCarrito(Long id);

    void eliminarCarrito(Long id);
}

