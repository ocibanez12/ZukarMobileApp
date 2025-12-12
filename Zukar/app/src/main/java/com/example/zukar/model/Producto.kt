package com.example.zukar.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "producto")
data class Producto(
    @PrimaryKey
    val idProducto: Long? = null,
    val nombreProducto: String,
    val descripcion: String? = null,
    val precio: Double? = null,
    val imagen: String? = null,
    val fechaPublicacion: String? = null
)

