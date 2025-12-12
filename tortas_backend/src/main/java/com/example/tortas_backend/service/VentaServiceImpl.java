package com.example.tortas_backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.tortas_backend.dto.DetalleVentaDTO;
import com.example.tortas_backend.dto.VentaDTO;
import com.example.tortas_backend.model.DetalleVenta;
import com.example.tortas_backend.model.Venta;
import com.example.tortas_backend.repository.VentaRepository;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository repository;

    public VentaServiceImpl(VentaRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Venta crearVenta(VentaDTO dto) {
        Venta venta = new Venta();
        venta.setCorreoUsuario(dto.correoUsuario != null ? dto.correoUsuario : "");
        
        if (dto.fechaVenta != null) {
            venta.setFechaVenta(dto.fechaVenta);
        } else {
            venta.setFechaVenta(LocalDateTime.now());
        }
        
        venta.setEstadoVenta(dto.estadoVenta != null ? dto.estadoVenta : "PENDIENTE");
        venta.setTotalVenta(dto.totalVenta != null ? dto.totalVenta : 0.0);
        
        // Crear detalles de venta
        if (dto.detalles != null && !dto.detalles.isEmpty()) {
            for (DetalleVentaDTO detalleDTO : dto.detalles) {
                DetalleVenta detalle = new DetalleVenta();
                detalle.setVenta(venta);
                detalle.setProductoId(detalleDTO.productoId);
                detalle.setCantidad(detalleDTO.cantidad);
                detalle.setSubtotal(detalleDTO.subtotal);
                venta.getDetalles().add(detalle);
            }
        }
        
        return repository.save(venta);
    }

    @Override
    public List<Venta> listar() {
        return repository.findAll();
    }

    @Override
    public Venta obtenerPorId(Long id) {
        Optional<Venta> venta = repository.findById(id);
        return venta.orElse(null);
    }
}

