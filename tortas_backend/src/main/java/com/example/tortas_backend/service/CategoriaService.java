package com.example.tortas_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.tortas_backend.model.Categoria;
import com.example.tortas_backend.repository.CategoriaRepository;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public Categoria guardar(Categoria categoria) {
        if (categoria.getNombre() == null || categoria.getNombre().isBlank()) {
            throw new RuntimeException("El nombre de la categoría es obligatorio");
        }
        
        // Verificar si ya existe una categoría con el mismo nombre
        Optional<Categoria> categoriaExistente = categoriaRepository.findByNombre(categoria.getNombre().trim());
        if (categoriaExistente.isPresent() && 
            (categoria.getId() == null || !categoriaExistente.get().getId().equals(categoria.getId()))) {
            throw new RuntimeException("Ya existe una categoría con el nombre: " + categoria.getNombre());
        }
        
        categoria.setNombre(categoria.getNombre().trim());
        return categoriaRepository.save(categoria);
    }

    public Optional<Categoria> obtenerPorId(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return categoriaRepository.findById(id);
    }

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    @Transactional
    public Categoria actualizar(Long id, Categoria categoriaActualizada) {
        if (id == null) {
            throw new RuntimeException("El id no puede ser nulo");
        }
        
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + id));
        
        if (categoriaActualizada.getNombre() != null && !categoriaActualizada.getNombre().isBlank()) {
            // Verificar si el nuevo nombre ya existe en otra categoría
            Optional<Categoria> categoriaConNombre = categoriaRepository.findByNombre(categoriaActualizada.getNombre().trim());
            if (categoriaConNombre.isPresent()) {
                Long idCategoriaExistente = categoriaConNombre.get().getId();
                if (idCategoriaExistente != null && !idCategoriaExistente.equals(id)) {
                    throw new RuntimeException("Ya existe una categoría con el nombre: " + categoriaActualizada.getNombre());
                }
            }
            categoria.setNombre(categoriaActualizada.getNombre().trim());
        }
        
        if (categoriaActualizada.getDescripcion() != null) {
            categoria.setDescripcion(categoriaActualizada.getDescripcion());
        }
        
        // save() de JPA siempre retorna la entidad guardada (nunca null en la práctica)
        return categoriaRepository.save(categoria);
    }

    @Transactional
    public void eliminar(Long id) {
        if (id == null) {
            throw new RuntimeException("El id no puede ser nulo");
        }
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada con id: " + id);
        }
        categoriaRepository.deleteById(id);
    }
}
