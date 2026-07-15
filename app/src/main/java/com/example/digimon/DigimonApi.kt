package com.example.digimon

import retrofit2.http.GET
import retrofit2.http.Path

interface DigimonApi {
    @GET("api/digimon")
    suspend fun getAllDigimons(): List<DigimonModel>

    @GET("api/digimon/name/{name}")
    suspend fun getDigimonByName(@Path("name") name: String): List<DigimonModel>
}