package com.example.tortas_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.tortas_backend.dto.ConversacionDTO;
import com.example.tortas_backend.dto.MensajeDTO;
import com.example.tortas_backend.dto.MensajeResponse;
import com.example.tortas_backend.service.MensajeService;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/mensajes")
@CrossOrigin("*")
public class MensajeController {

    private final MensajeService mensajeService;

    public MensajeController(MensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }

    @GetMapping
    public List<MensajeResponse> getAll() {
        return mensajeService.getAll();
    }

    @GetMapping("/conversaciones")
    public ResponseEntity<?> obtenerConversaciones(Authentication authentication) {
        try {
            String correoUsuario = authentication != null ? authentication.getName() : null;
            if (correoUsuario == null || correoUsuario.isEmpty()) {
                return ResponseEntity.status(401).body("Usuario no autenticado");
            }
            
            List<ConversacionDTO> conversaciones = mensajeService.obtenerConversaciones(correoUsuario);
            return ResponseEntity.ok(conversaciones);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al obtener conversaciones: " + e.getMessage());
        }
    }

    @GetMapping("/conversacion/{otroUsuarioCorreo}")
    public ResponseEntity<?> obtenerMensajes(@PathVariable String otroUsuarioCorreo, Authentication authentication) {
        try {
            String correoUsuario = authentication != null ? authentication.getName() : null;
            if (correoUsuario == null || correoUsuario.isEmpty()) {
                return ResponseEntity.status(401).body("Usuario no autenticado");
            }
            
            List<MensajeResponse> mensajes = mensajeService.obtenerMensajes(correoUsuario, otroUsuarioCorreo);
            return ResponseEntity.ok(mensajes);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al obtener mensajes: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody MensajeDTO dto, Authentication authentication) {
        try {
            // Obtener el correo del usuario autenticado y usarlo como remitente
            String correoUsuario = authentication != null ? authentication.getName() : null;
            if (correoUsuario == null || correoUsuario.isEmpty()) {
                return ResponseEntity.status(401).body("Usuario no autenticado");
            }
            
            // Asegurar que el remitente sea el usuario autenticado
            dto.setRemitente(correoUsuario);
            
            MensajeResponse mensaje = mensajeService.create(dto);
            return ResponseEntity.ok(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al enviar mensaje: " + e.getMessage());
        }
    }
}

