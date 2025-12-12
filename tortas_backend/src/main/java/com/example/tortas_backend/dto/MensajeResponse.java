package com.example.tortas_backend.dto;

import java.time.LocalDateTime;

public class MensajeResponse {

    private Long mensajeId;
    private String remitente;
    private String destinatario;
    private String contenido;
    private LocalDateTime fechaEnvio;

    public MensajeResponse(Long mensajeId, String remitente, String destinatario,
                              String contenido, LocalDateTime fechaEnvio) {
        this.mensajeId = mensajeId;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.contenido = contenido;
        this.fechaEnvio = fechaEnvio;
    }

    public Long getMensajeId() { return mensajeId; }
    public String getRemitente() { return remitente; }
    public String getDestinatario() { return destinatario; }
    public String getContenido() { return contenido; }
    public LocalDateTime getFechaEnvio() { return fechaEnvio; }
}

