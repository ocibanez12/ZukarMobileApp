package com.example.zukar.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "carrito_compra")
data class CarritoCompra(
    @PrimaryKey
    val carritoCompraId: String,
    val usuarioId: String? = null,
    val fechaCompra: String? = null,
    val totalCarrito: String? = null,
    val cantidadProducto: Int? = null
)

