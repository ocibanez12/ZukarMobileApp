package com.example.tortas_backend.dto;

import jakarta.validation.constraints.NotBlank;

public class MensajeDTO {

    @NotBlank(message = "El remitente es obligatorio")
    private String remitente;

    @NotBlank(message = "El destinatario es obligatorio")
    private String destinatario;

    @NotBlank(message = "El contenido no puede estar vacío")
    private String contenido;

    // Getters y Setters
    public String getRemitente() { return remitente; }
    public void setRemitente(String remitente) { this.remitente = remitente; }

    public String getDestinatario() { return destinatario; }
    public void setDestinatario(String destinatario) { this.destinatario = destinatario; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
}

