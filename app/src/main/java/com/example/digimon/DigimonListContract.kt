package com.example.digimon

sealed class ListEvent {
    data object LoadDigimons : ListEvent()
    data object Retry : ListEvent()
    data class OnDigimonClick(val digimon: DigimonModel) : ListEvent()
}

data class ListState(
    val isLoading: Boolean = false,
    val digimons: List<DigimonModel> = emptyList(),
    val error: String? = null
)