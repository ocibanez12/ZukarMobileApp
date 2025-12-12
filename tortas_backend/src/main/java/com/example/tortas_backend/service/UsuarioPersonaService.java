package com.example.tortas_backend.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.tortas_backend.dto.CambioContrasenaDTO;
import com.example.tortas_backend.dto.LoginDTO;
import com.example.tortas_backend.dto.LoginResponse;
import com.example.tortas_backend.dto.UsuarioDTO;
import com.example.tortas_backend.dto.UsuarioResponse;
import com.example.tortas_backend.model.Persona;
import com.example.tortas_backend.model.Usuario;
import com.example.tortas_backend.repository.PersonaRepository;
import com.example.tortas_backend.repository.UsuarioRepository;
import com.example.tortas_backend.util.JwtUtil;

@Service
public class UsuarioPersonaService {
    @Autowired
    private PersonaRepository personaRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    public ResponseEntity<?> usuarioAlmacenar(UsuarioDTO dto) {
        UsuarioResponse response = new UsuarioResponse();

        if(usuarioRepository.existsById(dto.getCorreo())) {
            response.setEstado("Error");
            response.setMensaje("Correo ingresado ya existe");

            return ResponseEntity.ok(response);
        }

        if(personaRepository.existsById(dto.getRut())) {
            response.setEstado("Error");
            response.setMensaje("Rut ingresado ya existe");

            return ResponseEntity.ok(response);
        }


        Persona persona = new Persona();
        Usuario usuario = new Usuario();

        persona.setRut(dto.getRut());
        persona.setNombre(dto.getNombre());
        persona.setAppaterno(dto.getAppaterno());
        persona.setApmaterno(dto.getApmaterno());

        personaRepository.save(persona);

        usuario.setCorreo(dto.getCorreo());
        // Hashear la contraseña con bcrypt antes de guardarla
        String contrasenaHasheada = passwordEncoder.encode(dto.getContrasena());
        usuario.setContrasena(contrasenaHasheada);
        usuario.setPersona(persona);
        // Asignar rol: si viene en el DTO, usarlo; si no, usar 1 (usuario común) por defecto
        usuario.setRol(dto.getRol() != null ? dto.getRol() : 1);

        usuarioRepository.save(usuario);

        response.setEstado("OK");
        response.setMensaje("Usuario creado exitosamente");
        response.setUsuarioDTO(dto);


        return ResponseEntity.ok(response); 
    }

    public List<UsuarioDTO> usuarioListar() {
        List<UsuarioDTO> listaFinal = new ArrayList<>();
        List<Usuario> usuarios = usuarioRepository.findAll();

        for(Usuario u: usuarios) {
            UsuarioDTO dto = new UsuarioDTO();
            dto.setCorreo(u.getCorreo());
            dto.setContrasena("***********");

            Persona persona = personaRepository.findById(u.getPersona().getRut()).get();
            dto.setRut(persona.getRut());
            dto.setNombre(persona.getNombre());
            dto.setAppaterno(persona.getAppaterno());
            dto.setApmaterno(persona.getApmaterno());
            dto.setRol(u.getRol());

            listaFinal.add(dto);
        }

        return listaFinal;
       
    }

    public ResponseEntity<?> validarCredenciales(LoginDTO dto) { 
        System.out.println("=== INTENTO DE LOGIN ===");
        System.out.println("Correo recibido: " + dto.getCorreo());
        System.out.println("Contraseña recibida: " + dto.getContrasena());
        
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(dto.getCorreo());
        
        if(usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            System.out.println("Usuario encontrado: " + usuario.getCorreo());
            System.out.println("Hash almacenado: " + usuario.getContrasena());
            System.out.println("Rol: " + usuario.getRol());
            
            if (usuario.getPersona() == null) {
                System.out.println("ERROR: Usuario no tiene Persona asociada");
                return ResponseEntity.status(401).body("Error: Usuario sin datos de persona");
            }
            
            // Comparar la contraseña ingresada con la contraseña hasheada almacenada
            boolean passwordMatches = passwordEncoder.matches(dto.getContrasena(), usuario.getContrasena());
            System.out.println("Contraseña coincide: " + passwordMatches);
            
            if(passwordMatches) {
                // Generar token JWT con el rol del usuario
                String token = jwtUtil.generateToken(dto.getCorreo(), usuario.getRol());
                System.out.println("Token generado exitosamente con rol: " + usuario.getRol());
                
                UsuarioDTO usuarioDTO = new UsuarioDTO();
                usuarioDTO.setCorreo(dto.getCorreo());
                usuarioDTO.setContrasena("***********");
                usuarioDTO.setRut(usuario.getPersona().getRut());
                usuarioDTO.setNombre(usuario.getPersona().getNombre());
                usuarioDTO.setAppaterno(usuario.getPersona().getAppaterno());
                usuarioDTO.setApmaterno(usuario.getPersona().getApmaterno());
                usuarioDTO.setRol(usuario.getRol());

                // Devolver token y usuario
                LoginResponse loginResponse = new LoginResponse(token, usuarioDTO);
                return ResponseEntity.ok(loginResponse);
            } else {
                // Contraseña incorrecta
                System.out.println("ERROR: Contraseña no coincide");
                return ResponseEntity.status(401).body("Correo o contraseña incorrectos");
            }
        } else {
            // Usuario no encontrado
            System.out.println("ERROR: Usuario no encontrado en la base de datos");
            return ResponseEntity.status(401).body("Correo o contraseña incorrectos");
        }
    }

    public ResponseEntity<?> cambiarContrasena(CambioContrasenaDTO dto) {
        UsuarioResponse response = new UsuarioResponse();
        
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(dto.getCorreo());
        
        if(usuarioOpt.isEmpty()) {
            response.setEstado("Error");
            response.setMensaje("Usuario no encontrado");
            return ResponseEntity.status(404).body(response);
        }
        
        Usuario usuario = usuarioOpt.get();
        
        // Validar que la nueva contraseña tenga al menos 8 caracteres
        if(dto.getNuevaContrasena() == null || dto.getNuevaContrasena().trim().length() < 8) {
            response.setEstado("Error");
            response.setMensaje("La contraseña debe tener al menos 8 caracteres");
            return ResponseEntity.status(400).body(response);
        }
        
        // Hashear la nueva contraseña con bcrypt
        String contrasenaHasheada = passwordEncoder.encode(dto.getNuevaContrasena());
        usuario.setContrasena(contrasenaHasheada);
        
        usuarioRepository.save(usuario);
        
        response.setEstado("OK");
        response.setMensaje("Contraseña actualizada exitosamente");
        
        return ResponseEntity.ok(response);
    }

    public UsuarioDTO obtenerPorCorreo(String correo) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(correo);
        if (usuarioOpt.isEmpty()) {
            return null;
        }
        
        Usuario usuario = usuarioOpt.get();
        UsuarioDTO dto = new UsuarioDTO();
        dto.setCorreo(usuario.getCorreo());
        dto.setContrasena("***********");
        
        if (usuario.getPersona() != null) {
            Persona persona = usuario.getPersona();
            dto.setRut(persona.getRut());
            dto.setNombre(persona.getNombre());
            dto.setAppaterno(persona.getAppaterno());
            dto.setApmaterno(persona.getApmaterno());
        }
        
        dto.setRol(usuario.getRol());
        
        return dto;
    }

    @org.springframework.transaction.annotation.Transactional
    public ResponseEntity<?> eliminarUsuario(String correo) {
        UsuarioResponse response = new UsuarioResponse();
        
        // Limpiar el correo (eliminar espacios, tabs, etc.)
        String correoLimpio = correo != null ? correo.trim() : "";
        
        if (correoLimpio.isEmpty()) {
            response.setEstado("Error");
            response.setMensaje("Correo inválido");
            return ResponseEntity.status(400).body(response);
        }
        
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(correoLimpio);
        
        if (usuarioOpt.isEmpty()) {
            response.setEstado("Error");
            response.setMensaje("Usuario no encontrado");
            return ResponseEntity.status(404).body(response);
        }
        
        Usuario usuario = usuarioOpt.get();
        
        // Obtener el RUT de la persona antes de eliminar
        String rutPersona = null;
        Persona persona = usuario.getPersona();
        if (persona != null) {
            rutPersona = persona.getRut();
            // Romper la relación bidireccional
            persona.setUsuario(null);
            personaRepository.save(persona);
        }
        
        // Eliminar el usuario primero usando deleteById para evitar problemas con el estado de la entidad
        usuarioRepository.deleteById(correoLimpio);
        usuarioRepository.flush(); // Forzar el flush para asegurar que se elimine
        
        // Luego eliminar la persona si existe
        if (rutPersona != null) {
            personaRepository.deleteById(rutPersona);
        }
        
        response.setEstado("OK");
        response.setMensaje("Usuario eliminado exitosamente");
        
        return ResponseEntity.ok(response);
    }
}
