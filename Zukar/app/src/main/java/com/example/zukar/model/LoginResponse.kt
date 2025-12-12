package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    val token: String,
    val usuario: UsuarioDTO
)

