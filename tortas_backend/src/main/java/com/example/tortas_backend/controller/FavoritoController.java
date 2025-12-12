package com.example.tortas_backend.controller;

import com.example.tortas_backend.dto.FavoritoDTO;
import com.example.tortas_backend.dto.FavoritoResponseDTO;
import com.example.tortas_backend.service.FavoritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favoritos")
@CrossOrigin("*")
public class FavoritoController {

    @Autowired
    private FavoritoService favoritoService;

    @PostMapping
    public ResponseEntity<?> agregarFavorito(@RequestBody FavoritoDTO dto, Authentication authentication) {
        try {
            // Obtener el correo del usuario autenticado
            String correoUsuario = authentication != null ? authentication.getName() : dto.getCorreoUsuario();
            if (correoUsuario == null || correoUsuario.isEmpty()) {
                return ResponseEntity.status(401).body("Usuario no autenticado");
            }
            
            dto.setCorreoUsuario(correoUsuario);
            favoritoService.agregarFavorito(dto);
            return ResponseEntity.ok().body("Favorito agregado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al agregar favorito: " + e.getMessage());
        }
    }

    @DeleteMapping
    public ResponseEntity<?> eliminarFavorito(@RequestBody FavoritoDTO dto, Authentication authentication) {
        try {
            // Obtener el correo del usuario autenticado
            String correoUsuario = authentication != null ? authentication.getName() : dto.getCorreoUsuario();
            if (correoUsuario == null || correoUsuario.isEmpty()) {
                return ResponseEntity.status(401).body("Usuario no autenticado");
            }
            
            dto.setCorreoUsuario(correoUsuario);
            favoritoService.eliminarFavorito(dto);
            return ResponseEntity.ok().body("Favorito eliminado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al eliminar favorito: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> obtenerFavoritos(Authentication authentication) {
        try {
            // Obtener el correo del usuario autenticado
            String correoUsuario = authentication != null ? authentication.getName() : null;
            if (correoUsuario == null || correoUsuario.isEmpty()) {
                return ResponseEntity.status(401).body("Usuario no autenticado");
            }
            
            List<FavoritoResponseDTO> favoritos = favoritoService.obtenerFavoritos(correoUsuario);
            return ResponseEntity.ok(favoritos);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al obtener favoritos: " + e.getMessage());
        }
    }

    @GetMapping("/verificar/{productoId}")
    public ResponseEntity<Boolean> verificarFavorito(@PathVariable Long productoId, Authentication authentication) {
        try {
            String correoUsuario = authentication != null ? authentication.getName() : null;
            if (correoUsuario == null || correoUsuario.isEmpty()) {
                return ResponseEntity.ok(false);
            }
            
            boolean existe = favoritoService.existeFavorito(correoUsuario, productoId);
            return ResponseEntity.ok(existe);
        } catch (Exception e) {
            return ResponseEntity.ok(false);
        }
    }
}

