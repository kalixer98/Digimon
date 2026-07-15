package com.example.digimon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DigimonDetailsViewModel(
    private val repository: DigimonRepository = DigimonRepository()
) : ViewModel() {

    private val _state = MutableStateFlow(DetailsState())
    val state: StateFlow<DetailsState> = _state.asStateFlow()

    fun handleEvent(event: DetailsEvent) {
        when (event) {
            is DetailsEvent.LoadDigimon -> loadDigimon(event.name)
            is DetailsEvent.Retry -> {
                val currentName = _state.value.digimon?.name
                if (currentName != null) {
                    loadDigimon(currentName)
                }
            }
        }
    }

    private fun loadDigimon(name: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            try {
                val result = repository.getDigimonByName(name)
                if (result != null) {
                    _state.update { it.copy(isLoading = false, digimon = result) }
                } else {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = "Digimon not found: $name"
                        )
                    }
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }
}