package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.ProductoDTO
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class ProductoRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun obtenerProductos(): Response<List<ProductoDTO>> {
        return api.obtenerProductos()
    }

    suspend fun obtenerMisProductos(): Response<List<ProductoDTO>> {
        return api.obtenerMisProductos()
    }

    suspend fun obtenerProducto(id: Long): Response<ProductoDTO> {
        return api.obtenerProducto(id)
    }

    suspend fun crearProducto(producto: ProductoDTO): Response<ProductoDTO> {
        return api.crearProducto(producto)
    }

    suspend fun actualizarProducto(id: Long, producto: ProductoDTO): Response<ProductoDTO> {
        return api.actualizarProducto(id, producto)
    }

    suspend fun eliminarProducto(id: Long): Response<Unit> {
        return api.eliminarProducto(id)
    }
}

