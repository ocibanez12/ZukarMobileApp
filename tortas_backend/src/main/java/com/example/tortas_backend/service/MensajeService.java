package com.example.tortas_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tortas_backend.dto.ConversacionDTO;
import com.example.tortas_backend.dto.MensajeDTO;
import com.example.tortas_backend.dto.MensajeResponse;
import com.example.tortas_backend.model.Mensaje;
import com.example.tortas_backend.model.Persona;
import com.example.tortas_backend.model.Usuario;
import com.example.tortas_backend.repository.MensajeRepository;
import com.example.tortas_backend.repository.PersonaRepository;
import com.example.tortas_backend.repository.UsuarioRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MensajeService {

    private final MensajeRepository mensajeRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PersonaRepository personaRepository;

    public MensajeService(MensajeRepository mensajeRepository) {
        this.mensajeRepository = mensajeRepository;
    }

    public List<MensajeResponse> getAll() {
        return mensajeRepository.findAll()
                .stream()
                .map(m -> new MensajeResponse(
                        m.getMensajeId(),
                        m.getRemitente(),
                        m.getDestinatario(),
                        m.getContenido(),
                        m.getFechaEnvio()
                ))
                .collect(Collectors.toList());
    }

    public MensajeResponse create(MensajeDTO dto) {
        Mensaje mensaje = new Mensaje(
                dto.getRemitente(),
                dto.getDestinatario(),
                dto.getContenido(),
                LocalDateTime.now()
        );

        Mensaje saved = mensajeRepository.save(mensaje);

        return new MensajeResponse(
                saved.getMensajeId(),
                saved.getRemitente(),
                saved.getDestinatario(),
                saved.getContenido(),
                saved.getFechaEnvio()
        );
    }
    
    public List<ConversacionDTO> obtenerConversaciones(String correoUsuario) {
        List<String> otrosUsuarios = mensajeRepository.findConversacionesByCorreoUsuario(correoUsuario);
        List<ConversacionDTO> conversaciones = new ArrayList<>();
        
        for (String otroCorreo : otrosUsuarios) {
            // Obtener el último mensaje entre estos dos usuarios
            List<Mensaje> mensajes = mensajeRepository.findMensajesEntreUsuarios(correoUsuario, otroCorreo);
            
            if (!mensajes.isEmpty()) {
                Mensaje ultimoMensaje = mensajes.get(mensajes.size() - 1);
                
                // Obtener nombre del otro usuario
                String otroUsuarioNombre = obtenerNombreUsuario(otroCorreo);
                
                // Contar mensajes no leídos (mensajes donde el destinatario es el usuario actual)
                long noLeidos = mensajes.stream()
                    .filter(m -> m.getDestinatario().equals(correoUsuario))
                    .count();
                
                ConversacionDTO conversacion = new ConversacionDTO(
                    otroCorreo,
                    otroUsuarioNombre,
                    ultimoMensaje.getContenido(),
                    ultimoMensaje.getFechaEnvio().toString(),
                    noLeidos
                );
                conversaciones.add(conversacion);
            }
        }
        
        // Ordenar por fecha del último mensaje (más reciente primero)
        conversaciones.sort(Comparator.comparing(ConversacionDTO::getUltimaFecha).reversed());
        
        return conversaciones;
    }
    
    public List<MensajeResponse> obtenerMensajes(String correoUsuario1, String correoUsuario2) {
        List<Mensaje> mensajes = mensajeRepository.findMensajesEntreUsuarios(correoUsuario1, correoUsuario2);
        return mensajes.stream()
                .map(m -> new MensajeResponse(
                        m.getMensajeId(),
                        m.getRemitente(),
                        m.getDestinatario(),
                        m.getContenido(),
                        m.getFechaEnvio()
                ))
                .collect(Collectors.toList());
    }
    
    private String obtenerNombreUsuario(String correo) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(correo);
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            if (usuario.getPersona() != null) {
                Persona persona = usuario.getPersona();
                return persona.getNombre() + " " + persona.getAppaterno();
            }
        }
        return correo; // Si no se encuentra, devolver el correo
    }
}

