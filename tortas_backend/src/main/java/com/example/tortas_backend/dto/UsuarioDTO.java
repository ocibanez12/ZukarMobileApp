package com.example.tortas_backend.dto;

public class UsuarioDTO {
    private String correo;
    private String contrasena;
    private String rut;
    private String nombre;
    private String appaterno;
    private String apmaterno;
    private Integer rol;

    public UsuarioDTO() {
        this.correo = "";
        this.contrasena = "";
        this.rut = "";
        this.nombre = "";
        this.appaterno = "";
        this.apmaterno = "";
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

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAppaterno() {
        return appaterno;
    }

    public void setAppaterno(String appaterno) {
        this.appaterno = appaterno;
    }

    public String getApmaterno() {
        return apmaterno;
    }

    public void setApmaterno(String apmaterno) {
        this.apmaterno = apmaterno;
    }

    public Integer getRol() {
        return rol;
    }

    public void setRol(Integer rol) {
        this.rol = rol;
    }

    
}
