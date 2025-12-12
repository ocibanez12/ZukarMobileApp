package com.example.tortas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tortas_backend.model.Comuna;

public interface ComunaRepository extends JpaRepository<Comuna, Long> {
}
