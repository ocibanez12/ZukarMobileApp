package com.example.tortas_backend.dto;

public class FavoritoDTO {
    private String correoUsuario;
    private Long productoId;

    public FavoritoDTO() {
    }

    public FavoritoDTO(String correoUsuario, Long productoId) {
        this.correoUsuario = correoUsuario;
        this.productoId = productoId;
    }

    public String getCorreoUsuario() {
        return correoUsuario;
    }

    public void setCorreoUsuario(String correoUsuario) {
        this.correoUsuario = correoUsuario;
    }

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }
}

