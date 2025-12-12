package com.example.tortas_backend.dto;

public class LoginDTO {
    private String correo;
    private String contrasena;

    public LoginDTO() {
        this.correo = "";
        this.contrasena = "";
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    
}
