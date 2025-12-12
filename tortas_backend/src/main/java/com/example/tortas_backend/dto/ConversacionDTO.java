package com.example.tortas_backend.dto;

public class ConversacionDTO {
    private String otroUsuarioCorreo;
    private String otroUsuarioNombre;
    private String ultimoMensaje;
    private String ultimaFecha;
    private Long noLeidos;

    public ConversacionDTO() {
    }

    public ConversacionDTO(String otroUsuarioCorreo, String otroUsuarioNombre, String ultimoMensaje, String ultimaFecha, Long noLeidos) {
        this.otroUsuarioCorreo = otroUsuarioCorreo;
        this.otroUsuarioNombre = otroUsuarioNombre;
        this.ultimoMensaje = ultimoMensaje;
        this.ultimaFecha = ultimaFecha;
        this.noLeidos = noLeidos;
    }

    public String getOtroUsuarioCorreo() {
        return otroUsuarioCorreo;
    }

    public void setOtroUsuarioCorreo(String otroUsuarioCorreo) {
        this.otroUsuarioCorreo = otroUsuarioCorreo;
    }

    public String getOtroUsuarioNombre() {
        return otroUsuarioNombre;
    }

    public void setOtroUsuarioNombre(String otroUsuarioNombre) {
        this.otroUsuarioNombre = otroUsuarioNombre;
    }

    public String getUltimoMensaje() {
        return ultimoMensaje;
    }

    public void setUltimoMensaje(String ultimoMensaje) {
        this.ultimoMensaje = ultimoMensaje;
    }

    public String getUltimaFecha() {
        return ultimaFecha;
    }

    public void setUltimaFecha(String ultimaFecha) {
        this.ultimaFecha = ultimaFecha;
    }

    public Long getNoLeidos() {
        return noLeidos;
    }

    public void setNoLeidos(Long noLeidos) {
        this.noLeidos = noLeidos;
    }
}

