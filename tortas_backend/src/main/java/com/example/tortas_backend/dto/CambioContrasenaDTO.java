package com.example.tortas_backend.dto;

public class CambioContrasenaDTO {
    private String correo;
    private String nuevaContrasena;

    public CambioContrasenaDTO() {
        this.correo = "";
        this.nuevaContrasena = "";
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNuevaContrasena() {
        return nuevaContrasena;
    }

    public void setNuevaContrasena(String nuevaContrasena) {
        this.nuevaContrasena = nuevaContrasena;
    }
}

