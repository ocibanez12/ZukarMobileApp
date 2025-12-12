package com.example.tortas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tortas_backend.model.DetalleVenta;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {
    
 }

