package com.example.tortas_backend.dto;

import java.time.LocalDateTime;
import java.util.List;

public class VentaDTO {
    public String correoUsuario;
    public LocalDateTime fechaVenta;
    public String estadoVenta;
    public Double totalVenta;
    public List<DetalleVentaDTO> detalles;
}

