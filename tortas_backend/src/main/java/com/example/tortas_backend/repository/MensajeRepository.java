package com.example.tortas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.tortas_backend.model.Mensaje;

import java.util.List;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {
    
    // Obtener mensajes entre dos usuarios
    @Query("SELECT m FROM Mensaje m WHERE " +
           "(m.remitente = :usuario1 AND m.destinatario = :usuario2) OR " +
           "(m.remitente = :usuario2 AND m.destinatario = :usuario1) " +
           "ORDER BY m.fechaEnvio ASC")
    List<Mensaje> findMensajesEntreUsuarios(@Param("usuario1") String usuario1, @Param("usuario2") String usuario2);
    
    // Obtener conversaciones de un usuario (usuarios con los que ha intercambiado mensajes)
    @Query("SELECT DISTINCT CASE " +
           "WHEN m.remitente = :correoUsuario THEN m.destinatario " +
           "ELSE m.remitente END " +
           "FROM Mensaje m " +
           "WHERE m.remitente = :correoUsuario OR m.destinatario = :correoUsuario")
    List<String> findConversacionesByCorreoUsuario(@Param("correoUsuario") String correoUsuario);
}

