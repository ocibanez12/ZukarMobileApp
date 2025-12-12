package com.example.tortas_backend.dto;

public class CarritoCompraDTO {
    private String carritoCompraId;
    private String usuarioId;
    private String fechaCompra;
    private String totalCarrito;
    private Integer cantidadProducto;

    public CarritoCompraDTO(){
        this.carritoCompraId = "";
        this.usuarioId = "";
        this.fechaCompra = " ";
        this.totalCarrito = "";
        this.cantidadProducto = 0;
    }

    public String getCarritoCompraId() {
        return carritoCompraId;
    }

    public void setCarritoCompraId(String carritoCompraId) {
        this.carritoCompraId = carritoCompraId;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(String fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public String getTotalCarrito() {
        return totalCarrito;
    }

    public void setTotalCarrito(String totalCarrito) {
        this.totalCarrito = totalCarrito;
    }

    public Integer getCantidadProducto() {
        return cantidadProducto;
    }

    public void setCantidadProducto(Integer cantidadProducto) {
        this.cantidadProducto = cantidadProducto;
    }

    
}

