package com.example.tortas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tortas_backend.model.Persona;

public interface PersonaRepository extends JpaRepository<Persona, String> {
    
}
