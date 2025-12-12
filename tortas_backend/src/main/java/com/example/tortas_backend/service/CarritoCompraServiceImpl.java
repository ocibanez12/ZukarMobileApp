package com.example.tortas_backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.tortas_backend.dto.CarritoCompraDTO;
import com.example.tortas_backend.model.CarritoCompra;
import com.example.tortas_backend.repository.CarritoCompraRepository;

@Service
public class CarritoCompraServiceImpl implements CarritoCompraService {

    private final CarritoCompraRepository repository;

    public CarritoCompraServiceImpl(CarritoCompraRepository repository) {
        this.repository = repository;
    }

    @Override
    public CarritoCompraDTO crearCarrito(CarritoCompraDTO dto) {
        CarritoCompra carrito = new CarritoCompra();
        
        if (dto.getUsuarioId() != null && !dto.getUsuarioId().isEmpty()) {
            carrito.setUsuarioId(Long.parseLong(dto.getUsuarioId()));
        }
        
        if (dto.getFechaCompra() != null && !dto.getFechaCompra().trim().isEmpty()) {
            carrito.setFechaCompra(LocalDate.parse(dto.getFechaCompra()));
        } else {
            carrito.setFechaCompra(LocalDate.now());
        }
        
        if (dto.getTotalCarrito() != null && !dto.getTotalCarrito().isEmpty()) {
            carrito.setTotalCarrito(Double.parseDouble(dto.getTotalCarrito()));
        }
        
        carrito.setCantidadProducto(dto.getCantidadProducto() != null ? dto.getCantidadProducto() : 0);
        
        CarritoCompra saved = repository.save(carrito);
        return convertirAEntity(saved);
    }

    @Override
    public List<CarritoCompraDTO> listarCarritos() {
        return repository.findAll().stream()
                .map(this::convertirAEntity)
                .collect(Collectors.toList());
    }

    @Override
    public CarritoCompraDTO buscarCarrito(Long id) {
        return repository.findById(id)
                .map(this::convertirAEntity)
                .orElse(null);
    }

    @Override
    public void eliminarCarrito(Long id) {
        repository.deleteById(id);
    }

    private CarritoCompraDTO convertirAEntity(CarritoCompra carrito) {
        CarritoCompraDTO dto = new CarritoCompraDTO();
        dto.setCarritoCompraId(carrito.getCarritoCompraId() != null ? carrito.getCarritoCompraId().toString() : "");
        dto.setUsuarioId(carrito.getUsuarioId() != null ? carrito.getUsuarioId().toString() : "");
        dto.setFechaCompra(carrito.getFechaCompra() != null ? carrito.getFechaCompra().toString() : "");
        dto.setTotalCarrito(carrito.getTotalCarrito() != null ? carrito.getTotalCarrito().toString() : "");
        dto.setCantidadProducto(carrito.getCantidadProducto());
        return dto;
    }
}

