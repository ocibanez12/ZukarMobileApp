package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class CarritoCompraDTO(
    @SerializedName("carritoCompraId")
    val carritoCompraId: String? = null,
    @SerializedName("usuarioId")
    val usuarioId: String? = null,
    @SerializedName("fechaCompra")
    val fechaCompra: String? = null,
    @SerializedName("totalCarrito")
    val totalCarrito: String? = null,
    @SerializedName("cantidadProducto")
    val cantidadProducto: Int? = null
)

