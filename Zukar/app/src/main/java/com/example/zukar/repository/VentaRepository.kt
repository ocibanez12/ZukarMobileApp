package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.VentaDTO
import com.example.zukar.model.VentaResponse
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class VentaRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun obtenerVentas(): Response<List<VentaResponse>> {
        return api.obtenerVentas()
    }

    suspend fun obtenerVenta(id: Long): Response<VentaResponse> {
        return api.obtenerVenta(id)
    }

    suspend fun crearVenta(venta: VentaDTO): Response<VentaResponse> {
        return api.crearVenta(venta)
    }
}

