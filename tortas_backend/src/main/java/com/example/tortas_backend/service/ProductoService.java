package com.example.tortas_backend.service;

import org.springframework.stereotype.Service;

import com.example.tortas_backend.model.Producto;
import com.example.tortas_backend.repository.ProductoRepository;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public List<Producto> listarPorVendedor(String correoVendedor) {
        return repository.findByCorreoVendedor(correoVendedor);
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Producto obtenerPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Producto actualizar(Long id, Producto productoActualizado) {
        return repository.findById(id).map(producto -> {
            producto.setNombre_producto(productoActualizado.getNombre_producto());
            producto.setDescripcion(productoActualizado.getDescripcion());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setImagen(productoActualizado.getImagen());
            producto.setTipo(productoActualizado.getTipo());
            producto.setFecha_publicacion(productoActualizado.getFecha_publicacion());
            return repository.save(producto);
        }).orElse(null);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
