package com.example.zukar.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "valoracion")
data class Valoracion(
    @PrimaryKey
    val valoracionId: Long? = null,
    val usuarioId: Long? = null,
    val puntuacion: Int,
    val comentario: String,
    val fecha: String? = null
)

