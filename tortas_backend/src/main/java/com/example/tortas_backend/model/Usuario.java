package com.example.tortas_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Usuario {
    @Id
    private String correo;
    private String contrasena;
    
    @jakarta.persistence.Column(nullable = false)
    private Integer rol = 1; // 1 = Usuario común, 2 = Administrador

    @OneToOne
    @JoinColumn(
        name = "rut_persona",
        referencedColumnName = "Rut",
        foreignKey = @ForeignKey(name="fk_usuario_persona")

    )
    
    private Persona persona;

    public Usuario() {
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

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Integer getRol() {
        return rol;
    }

    public void setRol(Integer rol) {
        this.rol = rol;
    }
    

    
}
