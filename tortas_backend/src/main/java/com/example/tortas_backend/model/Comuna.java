package com.example.tortas_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "comuna")
public class Comuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "comuna_id")
    private Long comunaId;

    @Column(name = "nombre_comuna", nullable = false)
    private String nombreComuna;

    // Relación con Región (muchas comunas pertenecen a una región)
    @ManyToOne
    @JoinColumn(name = "region_id", nullable = false)
    private Region region;

    public Comuna() {
    }

    public Comuna(String nombreComuna, Region region) {
        this.nombreComuna = nombreComuna;
        this.region = region;
    }

    // Getters y Setters
    public Long getComunaId() { return comunaId; }
    public void setComunaId(Long comunaId) { this.comunaId = comunaId; }

    public String getNombreComuna() { return nombreComuna; }
    public void setNombreComuna(String nombreComuna) { this.nombreComuna = nombreComuna; }

    public Region getRegion() { return region; }
    public void setRegion(Region region) { this.region = region; }
}