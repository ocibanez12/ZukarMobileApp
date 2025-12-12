package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class CompraDTO(
    @SerializedName("compraId")
    val compraId: String? = null,
    @SerializedName("nombreUsuario")
    val nombreUsuario: String? = null,
    @SerializedName("productoId")
    val productoId: String? = null,
    @SerializedName("fechaCompra")
    val fechaCompra: String? = null,
    @SerializedName("totalCompra")
    val totalCompra: String? = null
)

