package com.example.tortas_backend.repository;

import com.example.tortas_backend.model.Favorito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoritoRepository extends JpaRepository<Favorito, Long> {
    List<Favorito> findByCorreoUsuario(String correoUsuario);
    
    @Query("SELECT f FROM Favorito f WHERE f.correoUsuario = :correoUsuario AND f.producto.id_producto = :productoId")
    Optional<Favorito> findByCorreoUsuarioAndProductoId(@Param("correoUsuario") String correoUsuario, @Param("productoId") Long productoId);
    
    @Query("SELECT COUNT(f) > 0 FROM Favorito f WHERE f.correoUsuario = :correoUsuario AND f.producto.id_producto = :productoId")
    boolean existsByCorreoUsuarioAndProductoId(@Param("correoUsuario") String correoUsuario, @Param("productoId") Long productoId);
    
    @Modifying
    @Query("DELETE FROM Favorito f WHERE f.correoUsuario = :correoUsuario AND f.producto.id_producto = :productoId")
    void deleteByCorreoUsuarioAndProductoId(@Param("correoUsuario") String correoUsuario, @Param("productoId") Long productoId);
}

