package com.example.tortas_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@CrossOrigin("*")
public class TestController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private com.example.tortas_backend.repository.UsuarioRepository usuarioRepository;

    @Autowired
    private com.example.tortas_backend.repository.PersonaRepository personaRepository;

    @GetMapping("/hash")
    public String generarHash(@RequestParam String password) {
        return passwordEncoder.encode(password);
    }

    @GetMapping("/fix-admin")
    public String fixAdminPassword() {
        try {
            var usuarioOpt = usuarioRepository.findById("admin2@gmail.com");
            if (usuarioOpt.isPresent()) {
                var usuario = usuarioOpt.get();
                String hash = passwordEncoder.encode("admin123");
                usuario.setContrasena(hash);
                usuario.setRol(2); // Asegurar que sea admin
                usuarioRepository.save(usuario);
                return "✅ Contraseña del admin actualizada exitosamente.<br>" +
                       "Hash: " + hash + "<br><br>" +
                       "Ahora puedes iniciar sesión con:<br>" +
                       "Correo: admin2@gmail.com<br>" +
                       "Contraseña: admin123";
            } else {
                return "❌ Usuario admin2@gmail.com no encontrado.<br>" +
                       "Por favor, crea el usuario primero usando el script SQL.";
            }
        } catch (Exception e) {
            return "❌ Error: " + e.getMessage() + "<br>" +
                   "Stack: " + java.util.Arrays.toString(e.getStackTrace());
        }
    }

    @GetMapping("/create-admin")
    public String createAdmin() {
        try {
            String correoAdmin = "admin2@gmail.com";
            String rutAdmin = "22222222-2";
            
            // Verificar si ya existe el usuario
            var usuarioOpt = usuarioRepository.findById(correoAdmin);
            
            // Verificar si ya existe la persona
            var personaOpt = personaRepository.findById(rutAdmin);
            
            com.example.tortas_backend.model.Persona persona;
            
            // Si la persona existe, usarla; si no, crearla
            if (personaOpt.isPresent()) {
                persona = personaOpt.get();
                persona.setNombre("Admin");
                persona.setAppaterno("Sistema");
                persona.setApmaterno("Zukar");
                personaRepository.save(persona);
            } else {
                persona = new com.example.tortas_backend.model.Persona();
                persona.setRut(rutAdmin);
                persona.setNombre("Admin");
                persona.setAppaterno("Sistema");
                persona.setApmaterno("Zukar");
                personaRepository.save(persona);
            }
            
            // Si el usuario existe, actualizarlo; si no, crearlo
            com.example.tortas_backend.model.Usuario usuario;
            if (usuarioOpt.isPresent()) {
                usuario = usuarioOpt.get();
                usuario.setContrasena(passwordEncoder.encode("admin123"));
                usuario.setRol(2);
                usuario.setPersona(persona);
                usuarioRepository.save(usuario);
                return "✅ Usuario administrador actualizado exitosamente.<br>" +
                       "Correo: admin2@gmail.com<br>" +
                       "Contraseña: admin123<br>" +
                       "Rol: Administrador (2)";
            } else {
                usuario = new com.example.tortas_backend.model.Usuario();
                usuario.setCorreo(correoAdmin);
                usuario.setContrasena(passwordEncoder.encode("admin123"));
                usuario.setRol(2);
                usuario.setPersona(persona);
                usuarioRepository.save(usuario);
                return "✅ Usuario administrador creado exitosamente.<br>" +
                       "Correo: admin2@gmail.com<br>" +
                       "Contraseña: admin123<br>" +
                       "Rol: Administrador (2)";
            }
        } catch (Exception e) {
            return "❌ Error: " + e.getMessage() + "<br>" +
                   "Stack: " + java.util.Arrays.toString(e.getStackTrace());
        }
    }
}

