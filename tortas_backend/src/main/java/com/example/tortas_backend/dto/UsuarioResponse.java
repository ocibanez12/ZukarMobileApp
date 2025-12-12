package com.example.tortas_backend.dto;

public class UsuarioResponse {
    private String estado;
    private String mensaje;
    private UsuarioDTO usuarioDTO;

    public UsuarioResponse() { 
        this.estado = "";
        this.mensaje = "";
        this.usuarioDTO = new UsuarioDTO();
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public UsuarioDTO getUsuarioDTO() {
        return usuarioDTO;
    }

    public void setUsuarioDTO(UsuarioDTO usuarioDTO) {
        this.usuarioDTO = usuarioDTO;
    }

    
}
