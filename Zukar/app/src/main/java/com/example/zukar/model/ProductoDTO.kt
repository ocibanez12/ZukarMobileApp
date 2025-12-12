package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class ProductoDTO(
    @SerializedName("id_producto")
    val idProducto: Long? = null,
    @SerializedName("nombre_producto")
    val nombreProducto: String,
    val descripcion: String? = null,
    val precio: Double? = null,
    val imagen: String? = null,
    @SerializedName("fecha_publicacion")
    val fechaPublicacion: String? = null,
    @SerializedName("correoVendedor")
    val correoVendedor: String? = null,
    val tipo: String? = null
)

