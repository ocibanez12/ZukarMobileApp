package com.example.tortas_backend.service;

import java.util.List;
import com.example.tortas_backend.dto.ValoracionDTO;
import com.example.tortas_backend.model.Valoracion;

public interface ValoracionService {

    Valoracion crear(ValoracionDTO dto);

    Valoracion obtenerPorId(Long id);

    List<Valoracion> listar();

    void eliminar(Long id);
}

