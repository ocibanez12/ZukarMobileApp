package com.example.tortas_backend.dto;

import com.example.tortas_backend.model.Region;

public class RegionResponse {
    private String estado;
    private String mensaje;
    private Region region;

    public RegionResponse(){
        this.estado = "";
        this.mensaje = "";
        this.region = new Region();

        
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

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }
}
