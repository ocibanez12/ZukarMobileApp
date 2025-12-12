package com.example.zukar.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mensaje")
data class Mensaje(
    @PrimaryKey
    val mensajeId: Long? = null,
    val remitente: String,
    val destinatario: String,
    val contenido: String,
    val fechaEnvio: String? = null
)

