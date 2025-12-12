package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.CompraDTO
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class CompraRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun obtenerCompras(): Response<List<CompraDTO>> {
        return api.obtenerCompras()
    }

    suspend fun obtenerCompra(id: Long): Response<CompraDTO> {
        return api.obtenerCompra(id)
    }

    suspend fun crearCompra(compra: CompraDTO): Response<CompraDTO> {
        return api.crearCompra(compra)
    }

    suspend fun eliminarCompra(id: Long): Response<Unit> {
        return api.eliminarCompra(id)
    }
}

