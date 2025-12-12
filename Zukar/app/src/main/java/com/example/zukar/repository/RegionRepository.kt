package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.model.RegionDTO
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class RegionRepository {
    private val api: ApiService = RetrofitProvider.create()

    suspend fun crearRegion(region: RegionDTO): Response<RegionDTO> {
        return api.crearRegion(region)
    }
}

