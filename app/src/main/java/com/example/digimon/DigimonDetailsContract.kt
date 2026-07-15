package com.example.digimon

sealed class DetailsEvent {
    data class LoadDigimon(val name: String) : DetailsEvent()
    data object Retry : DetailsEvent()
}

data class DetailsState(
    val isLoading: Boolean = false,
    val digimon: DigimonModel? = null,
    val error: String? = null
)