package com.example.tortas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tortas_backend.model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> { 
    
}

