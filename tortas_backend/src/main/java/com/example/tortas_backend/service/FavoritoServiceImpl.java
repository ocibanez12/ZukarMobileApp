package com.example.tortas_backend.service;

import com.example.tortas_backend.dto.FavoritoDTO;
import com.example.tortas_backend.dto.FavoritoResponseDTO;
import com.example.tortas_backend.model.Favorito;
import com.example.tortas_backend.model.Producto;
import com.example.tortas_backend.repository.FavoritoRepository;
import com.example.tortas_backend.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FavoritoServiceImpl implements FavoritoService {

    @Autowired
    private FavoritoRepository favoritoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    @Transactional
    public void agregarFavorito(FavoritoDTO dto) {
        // Verificar si ya existe
        if (favoritoRepository.existsByCorreoUsuarioAndProductoId(dto.getCorreoUsuario(), dto.getProductoId())) {
            return; // Ya existe, no hacer nada
        }

        // Obtener el producto
        Optional<Producto> productoOpt = productoRepository.findById(dto.getProductoId());
        if (productoOpt.isEmpty()) {
            throw new RuntimeException("Producto no encontrado");
        }

        // Crear y guardar el favorito
        Favorito favorito = new Favorito();
        favorito.setCorreoUsuario(dto.getCorreoUsuario());
        favorito.setProducto(productoOpt.get());
        favoritoRepository.save(favorito);
    }

    @Override
    @Transactional
    public void eliminarFavorito(FavoritoDTO dto) {
        favoritoRepository.deleteByCorreoUsuarioAndProductoId(
            dto.getCorreoUsuario(), 
            dto.getProductoId()
        );
    }

    @Override
    public List<FavoritoResponseDTO> obtenerFavoritos(String correoUsuario) {
        List<Favorito> favoritos = favoritoRepository.findByCorreoUsuario(correoUsuario);
        
        return favoritos.stream().map(favorito -> {
            Producto producto = favorito.getProducto();
            FavoritoResponseDTO dto = new FavoritoResponseDTO();
            dto.setProductoId(producto.getId_producto());
            dto.setNombre(producto.getNombre_producto());
            dto.setDescripcion(producto.getDescripcion());
            dto.setPrecio(producto.getPrecio());
            dto.setImagen(producto.getImagen());
            dto.setTipo(producto.getTipo());
            dto.setFechaPublicacion(producto.getFecha_publicacion() != null ? 
                producto.getFecha_publicacion().toString() : null);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public boolean existeFavorito(String correoUsuario, Long productoId) {
        return favoritoRepository.existsByCorreoUsuarioAndProductoId(correoUsuario, productoId);
    }
}

