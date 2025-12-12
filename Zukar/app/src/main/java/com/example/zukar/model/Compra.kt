package com.example.zukar.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "compra")
data class Compra(
    @PrimaryKey
    val compraId: String,
    val nombreUsuario: String? = null,
    val productoId: String? = null,
    val fechaCompra: String? = null,
    val totalCompra: String? = null
)

