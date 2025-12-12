package com.example.tortas_backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tortas_backend.model.CarritoCompra;

public interface CarritoCompraRepository extends JpaRepository<CarritoCompra, Long> {
}

