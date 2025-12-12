package com.example.tortas_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tortas_backend.dto.CambioContrasenaDTO;
import com.example.tortas_backend.dto.LoginDTO;
import com.example.tortas_backend.dto.UsuarioDTO;
import com.example.tortas_backend.service.UsuarioPersonaService;
import com.example.tortas_backend.util.SecurityUtil;
import org.springframework.http.HttpStatus;


@RestController
@RequestMapping("/usuario")
@CrossOrigin("*")
public class UsuarioController {
    @Autowired
    private UsuarioPersonaService usuarioPersonaService;

    @PostMapping
    public ResponseEntity<?> usuarioAlmacenar(@RequestBody UsuarioDTO dto) {
        return usuarioPersonaService.usuarioAlmacenar(dto);
    }

    @GetMapping
    public ResponseEntity<?> usuarioListar() {
        // Solo administradores pueden listar todos los usuarios
        if (!SecurityUtil.isAdmin()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Acceso denegado: se requiere rol de administrador");
        }
        return ResponseEntity.ok(usuarioPersonaService.usuarioListar());
    }

    @PostMapping("/login")
    public ResponseEntity<?> validarCredenciales(@RequestBody LoginDTO dto) {
        return usuarioPersonaService.validarCredenciales(dto);
    }

    @PutMapping("/cambiar-contrasena")
    public ResponseEntity<?> cambiarContrasena(@RequestBody CambioContrasenaDTO dto) {
        return usuarioPersonaService.cambiarContrasena(dto);
    }

    @GetMapping("/{correo}")
    public ResponseEntity<UsuarioDTO> obtenerPorCorreo(@PathVariable String correo) {
        UsuarioDTO usuario = usuarioPersonaService.obtenerPorCorreo(correo);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<?> eliminarUsuario(@org.springframework.web.bind.annotation.RequestParam String correo) {
        System.out.println("=== INTENTO DE ELIMINAR USUARIO ===");
        System.out.println("Correo a eliminar: " + correo);
        
        // Solo administradores pueden eliminar usuarios
        boolean isAdmin = SecurityUtil.isAdmin();
        System.out.println("¿Es admin?: " + isAdmin);
        
        if (!isAdmin) {
            System.out.println("ERROR: Usuario no es admin, acceso denegado");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Acceso denegado: se requiere rol de administrador");
        }
        
        System.out.println("Usuario es admin, procediendo a eliminar...");
        // Usar RequestParam en lugar de PathVariable para evitar problemas con caracteres especiales
        return usuarioPersonaService.eliminarUsuario(correo);
    }
}
