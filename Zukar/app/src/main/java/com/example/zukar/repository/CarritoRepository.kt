package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.CarritoCompraDTO
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class CarritoRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun obtenerCarritos(): Response<List<CarritoCompraDTO>> {
        return api.obtenerCarritos()
    }

    suspend fun obtenerCarrito(id: Long): Response<CarritoCompraDTO> {
        return api.obtenerCarrito(id)
    }

    suspend fun crearCarrito(carrito: CarritoCompraDTO): Response<CarritoCompraDTO> {
        return api.crearCarrito(carrito)
    }

    suspend fun eliminarCarrito(id: Long): Response<Unit> {
        return api.eliminarCarrito(id)
    }
}

