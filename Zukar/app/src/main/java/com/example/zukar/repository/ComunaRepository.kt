package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.ComunaDTO
import com.example.zukar.model.ComunaResponse
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class ComunaRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun obtenerComunas(): Response<List<ComunaResponse>> {
        return api.obtenerComunas()
    }

    suspend fun crearComuna(comuna: ComunaDTO): Response<ComunaResponse> {
        return api.crearComuna(comuna)
    }
}

