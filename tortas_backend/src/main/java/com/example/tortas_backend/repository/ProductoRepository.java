package com.example.tortas_backend.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.tortas_backend.model.Producto;

import java.util.List;


public interface ProductoRepository extends JpaRepository<Producto, Long> {
    @Query("SELECT p FROM Producto p WHERE p.correoVendedor = :correoVendedor")
    List<Producto> findByCorreoVendedor(@Param("correoVendedor") String correoVendedor);
}

