package com.example.tortas_backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tortas_backend.model.Compra;

public interface CompraRepository extends JpaRepository<Compra, Long> {
}

