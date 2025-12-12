package com.example.tortas_backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.tortas_backend.dto.ValoracionDTO;
import com.example.tortas_backend.model.Valoracion;
import com.example.tortas_backend.repository.ValoracionRepository;

@Service
public class ValoracionServiceImpl implements ValoracionService {

    private final ValoracionRepository repository;

    public ValoracionServiceImpl(ValoracionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Valoracion crear(ValoracionDTO dto) {
        Valoracion valoracion = new Valoracion();
        valoracion.setUsuarioId(dto.usuarioId);
        valoracion.setPuntuacion(dto.puntuacion);
        valoracion.setComentario(dto.comentario);
        
        if (dto.fecha != null) {
            valoracion.setFecha(dto.fecha);
        } else {
            valoracion.setFecha(LocalDateTime.now());
        }
        
        return repository.save(valoracion);
    }

    @Override
    public Valoracion obtenerPorId(Long id) {
        Optional<Valoracion> valoracion = repository.findById(id);
        return valoracion.orElse(null);
    }

    @Override
    public List<Valoracion> listar() {
        return repository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

