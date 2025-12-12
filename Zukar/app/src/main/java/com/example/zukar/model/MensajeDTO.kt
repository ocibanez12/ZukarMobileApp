package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class MensajeDTO(
    val remitente: String,
    val destinatario: String,
    val contenido: String
)

data class MensajeResponse(
    @SerializedName("mensajeId")
    val mensajeId: Long,
    val remitente: String,
    val destinatario: String,
    val contenido: String,
    @SerializedName("fechaEnvio")
    val fechaEnvio: String
)

