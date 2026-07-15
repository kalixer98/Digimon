package com.example.digimon

class DigimonRepository(
    private val api: DigimonApi = RetrofitProvider.api
) {
    suspend fun getAllDigimons(): List<DigimonModel> {
        return try {
            api.getAllDigimons()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getDigimonByName(name: String): DigimonModel? {
        return try {
            api.getDigimonByName(name).firstOrNull()
        } catch (e: Exception) {
            null
        }
    }
}