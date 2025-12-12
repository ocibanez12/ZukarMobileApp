package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.ValoracionDTO
import com.example.zukar.model.ValoracionResponse
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class ValoracionRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun obtenerValoraciones(): Response<List<ValoracionResponse>> {
        return api.obtenerValoraciones()
    }

    suspend fun obtenerValoracion(id: Long): Response<ValoracionResponse> {
        return api.obtenerValoracion(id)
    }

    suspend fun crearValoracion(valoracion: ValoracionDTO): Response<ValoracionResponse> {
        return api.crearValoracion(valoracion)
    }

    suspend fun eliminarValoracion(id: Long): Response<Unit> {
        return api.eliminarValoracion(id)
    }
}

