package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class ValoracionDTO(
    @SerializedName("usuarioId")
    val usuarioId: Long? = null,
    val puntuacion: Int,
    val comentario: String,
    val fecha: String? = null
)

data class ValoracionResponse(
    @SerializedName("valoracionId")
    val valoracionId: Long? = null,
    @SerializedName("usuarioId")
    val usuarioId: Long? = null,
    val puntuacion: Int? = null,
    val comentario: String? = null,
    val fecha: String? = null
)

