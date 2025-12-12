package com.example.tortas_backend.dto;

public class ComunaResponse {

    private Long comunaId;
    private String nombreComuna;
    private String regionId;
    private String nombreRegion;

    public ComunaResponse(Long comunaId, String nombreComuna, String regionId, String nombreRegion) {
        this.comunaId = comunaId;
        this.nombreComuna = nombreComuna;
        this.regionId = regionId;
        this.nombreRegion = nombreRegion;
    }

    // Getters
    public Long getComunaId() { return comunaId; }
    public String getNombreComuna() { return nombreComuna; }
    public String getRegionId() { return regionId; }
    public String getNombreRegion() { return nombreRegion; }
}   
