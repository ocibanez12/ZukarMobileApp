package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class DetalleVentaDTO(
    @SerializedName("productoId")
    val productoId: Long? = null,
    val cantidad: Int? = null,
    val subtotal: Double? = null
)

data class VentaDTO(
    @SerializedName("usuarioId")
    val usuarioId: Long? = null,
    @SerializedName("fechaVenta")
    val fechaVenta: String? = null,
    @SerializedName("estadoVenta")
    val estadoVenta: String? = null,
    @SerializedName("totalVenta")
    val totalVenta: Double? = null,
    val detalles: List<DetalleVentaDTO>? = null
)

data class VentaResponse(
    @SerializedName("ventaId")
    val ventaId: Long? = null,
    @SerializedName("usuarioId")
    val usuarioId: Long? = null,
    @SerializedName("fechaVenta")
    val fechaVenta: String? = null,
    @SerializedName("estadoVenta")
    val estadoVenta: String? = null,
    @SerializedName("totalVenta")
    val totalVenta: Double? = null
)

