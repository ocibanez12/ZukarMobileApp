package com.example.zukar.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "venta")
data class Venta(
    @PrimaryKey
    val ventaId: Long? = null,
    val usuarioId: Long? = null,
    val fechaVenta: String? = null,
    val estadoVenta: String? = null,
    val totalVenta: Double? = null
)

