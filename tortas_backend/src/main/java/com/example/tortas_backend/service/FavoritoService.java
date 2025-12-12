package com.example.tortas_backend.service;

import com.example.tortas_backend.dto.FavoritoDTO;
import com.example.tortas_backend.dto.FavoritoResponseDTO;

import java.util.List;

public interface FavoritoService {
    void agregarFavorito(FavoritoDTO dto);
    void eliminarFavorito(FavoritoDTO dto);
    List<FavoritoResponseDTO> obtenerFavoritos(String correoUsuario);
    boolean existeFavorito(String correoUsuario, Long productoId);
}

