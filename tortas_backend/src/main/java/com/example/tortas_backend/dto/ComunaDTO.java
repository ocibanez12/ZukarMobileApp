package com.example.tortas_backend.dto;


public class ComunaDTO {
    private String nombreComuna;
    private String regionId;

    public ComunaDTO() {}

    public String getNombreComuna() { return nombreComuna; }
    public void setNombreComuna(String nombreComuna) { this.nombreComuna = nombreComuna; }

    public String getRegionId() { return regionId; }
    public void setRegionId(String regionId) { this.regionId = regionId; }
}

