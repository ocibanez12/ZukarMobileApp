package com.example.zukar.model

import com.google.gson.annotations.SerializedName

data class ComunaDTO(
    @SerializedName("nombreComuna")
    val nombreComuna: String,
    @SerializedName("regionId")
    val regionId: Long
)

data class ComunaResponse(
    @SerializedName("comunaId")
    val comunaId: Long? = null,
    @SerializedName("nombreComuna")
    val nombreComuna: String? = null,
    @SerializedName("regionId")
    val regionId: Long? = null,
    @SerializedName("nombreRegion")
    val nombreRegion: String? = null
)

