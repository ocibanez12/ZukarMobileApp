package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class CategoriaDTO(
    val id: Long? = null,
    val nombre: String,
    val descripcion: String? = null
)

