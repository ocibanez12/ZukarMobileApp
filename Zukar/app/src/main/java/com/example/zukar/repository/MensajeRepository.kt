package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.ConversacionDTO
import com.example.zukar.model.MensajeDTO
import com.example.zukar.model.MensajeResponse
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class MensajeRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun obtenerMensajes(): Response<List<MensajeResponse>> {
        return api.obtenerMensajes()
    }

    suspend fun obtenerConversaciones(): Response<List<ConversacionDTO>> {
        return api.obtenerConversaciones()
    }

    suspend fun obtenerMensajesConversacion(otroUsuarioCorreo: String): Response<List<MensajeResponse>> {
        return api.obtenerMensajesConversacion(otroUsuarioCorreo)
    }

    suspend fun crearMensaje(mensaje: MensajeDTO): Response<MensajeResponse> {
        return api.crearMensaje(mensaje)
    }
}

