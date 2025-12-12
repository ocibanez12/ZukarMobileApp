package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class ConversacionDTO(
    @SerializedName("otroUsuarioCorreo")
    val otroUsuarioCorreo: String,
    @SerializedName("otroUsuarioNombre")
    val otroUsuarioNombre: String? = null,
    @SerializedName("ultimoMensaje")
    val ultimoMensaje: String? = null,
    @SerializedName("ultimaFecha")
    val ultimaFecha: String? = null,
    @SerializedName("noLeidos")
    val noLeidos: Long? = 0
)

