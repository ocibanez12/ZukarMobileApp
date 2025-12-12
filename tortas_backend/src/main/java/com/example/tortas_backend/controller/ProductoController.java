package com.example.tortas_backend.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.tortas_backend.model.Producto;
import com.example.tortas_backend.service.ProductoService;
import com.example.tortas_backend.util.SecurityUtil;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin("*")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    @GetMapping("/mis-productos")
    public List<Producto> listarMisProductos(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            System.out.println("ADVERTENCIA: Intento de listar productos sin autenticación");
            return List.of(); // Retornar lista vacía si no hay usuario autenticado
        }
        String correoUsuario = authentication.getName();
        System.out.println("Buscando productos para vendedor: " + correoUsuario);
        List<Producto> productos = service.listarPorVendedor(correoUsuario);
        System.out.println("Productos encontrados: " + productos.size());
        return productos;
    }

    @GetMapping("/{id}")
    public Producto obtener(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    public Producto crear(@RequestBody Producto producto, Authentication authentication) {
        // Obtener el correo del usuario autenticado y asignarlo como vendedor
        if (authentication != null && authentication.getName() != null) {
            String correoVendedor = authentication.getName();
            producto.setCorreoVendedor(correoVendedor);
            System.out.println("Producto creado por vendedor: " + correoVendedor);
        } else {
            System.out.println("ADVERTENCIA: Producto creado sin autenticación");
        }
        Producto guardado = service.guardar(producto);
        System.out.println("Producto guardado con ID: " + guardado.getId_producto() + ", correoVendedor: " + guardado.getCorreoVendedor());
        return guardado;
    }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        return service.actualizar(id, producto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id, Authentication authentication) {
        // Verificar que el usuario esté autenticado
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No autenticado");
        }
        
        String correoUsuario = authentication.getName();
        Producto producto = service.obtenerPorId(id);
        
        // Verificar que el producto existe
        if (producto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Producto no encontrado");
        }
        
        // Permitir eliminar si es admin O si es el dueño del producto
        boolean esAdmin = SecurityUtil.isAdmin();
        boolean esDueño = producto.getCorreoVendedor() != null && 
                          producto.getCorreoVendedor().equals(correoUsuario);
        
        System.out.println("Eliminar producto - ID: " + id);
        System.out.println("Usuario autenticado: " + correoUsuario);
        System.out.println("Correo vendedor del producto: " + producto.getCorreoVendedor());
        System.out.println("Es admin: " + esAdmin);
        System.out.println("Es dueño: " + esDueño);
        
        if (!esAdmin && !esDueño) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body("Acceso denegado: solo puedes eliminar tus propios productos");
        }
        
        service.eliminar(id);
        System.out.println("Producto eliminado exitosamente");
        return ResponseEntity.ok("Producto eliminado");
    }
}

