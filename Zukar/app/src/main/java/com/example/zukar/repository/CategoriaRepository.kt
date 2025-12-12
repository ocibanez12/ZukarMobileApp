package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.CategoriaDTO
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class CategoriaRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun obtenerCategorias(): Response<List<CategoriaDTO>> {
        return api.obtenerCategorias()
    }

    suspend fun obtenerCategoria(id: Long): Response<CategoriaDTO> {
        return api.obtenerCategoria(id)
    }

    suspend fun crearCategoria(categoria: CategoriaDTO): Response<CategoriaDTO> {
        return api.crearCategoria(categoria)
    }

    suspend fun eliminarCategoria(id: Long): Response<Unit> {
        return api.eliminarCategoria(id)
    }
}

