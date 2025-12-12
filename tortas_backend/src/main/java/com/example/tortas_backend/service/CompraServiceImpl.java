package com.example.tortas_backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.tortas_backend.dto.CompraDTO;
import com.example.tortas_backend.model.Compra;
import com.example.tortas_backend.repository.CompraRepository;

@Service
public class CompraServiceImpl implements CompraService {

    private final CompraRepository repository;

    public CompraServiceImpl(CompraRepository repository) {
        this.repository = repository;
    }

    @Override
    public CompraDTO crearCompra(CompraDTO dto) {
        Compra compra = new Compra();
        compra.setNombreUsuario(dto.getNombreUsuario());
        
        if (dto.getProductoId() != null && !dto.getProductoId().isEmpty()) {
            compra.setProductoId(Long.parseLong(dto.getProductoId()));
        }
        
        if (dto.getFechaCompra() != null && !dto.getFechaCompra().trim().isEmpty()) {
            compra.setFechaCompra(LocalDate.parse(dto.getFechaCompra()));
        } else {
            compra.setFechaCompra(LocalDate.now());
        }
        
        if (dto.getTotalCompra() != null && !dto.getTotalCompra().isEmpty()) {
            compra.setTotalCompra(Double.parseDouble(dto.getTotalCompra()));
        }
        
        Compra saved = repository.save(compra);
        return convertirAEntity(saved);
    }

    @Override
    public List<CompraDTO> listarCompras() {
        return repository.findAll().stream()
                .map(this::convertirAEntity)
                .collect(Collectors.toList());
    }

    @Override
    public CompraDTO buscarCompra(Long id) {
        return repository.findById(id)
                .map(this::convertirAEntity)
                .orElse(null);
    }

    @Override
    public void eliminarCompra(Long id) {
        repository.deleteById(id);
    }

    private CompraDTO convertirAEntity(Compra compra) {
        CompraDTO dto = new CompraDTO();
        dto.setCompraId(compra.getCompraId() != null ? compra.getCompraId().toString() : "");
        dto.setNombreUsuario(compra.getNombreUsuario());
        dto.setProductoId(compra.getProductoId() != null ? compra.getProductoId().toString() : "");
        dto.setFechaCompra(compra.getFechaCompra() != null ? compra.getFechaCompra().toString() : "");
        dto.setTotalCompra(compra.getTotalCompra() != null ? compra.getTotalCompra().toString() : "");
        return dto;
    }
}

