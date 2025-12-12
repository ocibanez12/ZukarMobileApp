package com.example.tortas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tortas_backend.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    // El método existsByCorreoAndContrasena ya no se usa porque ahora usamos bcrypt
    // La validación se hace con passwordEncoder.matches() en el servicio
}
