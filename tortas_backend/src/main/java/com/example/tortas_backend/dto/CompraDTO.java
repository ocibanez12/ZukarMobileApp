package com.example.tortas_backend.dto;

public class CompraDTO {
    private String compraId;
    private String nombreUsuario;
    private String productoId;
    private String fechaCompra;
    private String totalCompra;

    public CompraDTO() {
        this.compraId = "";
        this.nombreUsuario = "";
        this.productoId = "";
        this.fechaCompra = "";
        this.totalCompra = "";
    }

    public String getCompraId() {
        return compraId;
    }

    public void setCompraId(String compraId) {
        this.compraId = compraId;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getProductoId() {
        return productoId;
    }

    public void setProductoId(String productoId) {
        this.productoId = productoId;
    }

    public String getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(String fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public String getTotalCompra() {
        return totalCompra;
    }

    public void setTotalCompra(String totalCompra) {
        this.totalCompra = totalCompra;
    }

    
}


