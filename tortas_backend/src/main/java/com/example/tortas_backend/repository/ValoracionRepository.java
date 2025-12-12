package com.example.tortas_backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.tortas_backend.model.Valoracion;

public interface ValoracionRepository extends JpaRepository<Valoracion, Long> {

}

