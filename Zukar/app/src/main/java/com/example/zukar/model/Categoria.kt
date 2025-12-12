package com.example.zukar.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categoria")
data class Categoria(
    @PrimaryKey
    val id: Long? = null,
    val nombre: String,
    val descripcion: String? = null
)

