package com.example.digimon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DigimonListViewModel(
    private val repository: DigimonRepository = DigimonRepository()
) : ViewModel() {

    private val _state = MutableStateFlow(ListState())
    val state: StateFlow<ListState> = _state.asStateFlow()

    private val _navigationEvent = MutableStateFlow<DigimonListEvent?>(null)
    val navigationEvent: StateFlow<DigimonListEvent?> = _navigationEvent.asStateFlow()

    init {
        loadDigimons()
    }

    fun handleEvent(event: ListEvent) {
        when (event) {
            is ListEvent.LoadDigimons -> loadDigimons()
            is ListEvent.Retry -> loadDigimons()
            is ListEvent.OnDigimonClick -> _navigationEvent.value = DigimonListEvent.NavigateToDetails(event.digimon)
        }
    }
    fun clearNavigationEvent() {
        _navigationEvent.value = null
    }

    private fun loadDigimons() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            try {
                val result = repository.getAllDigimons()
                if (result.isNotEmpty()) {
                    _state.update { it.copy(isLoading = false, digimons = result) }
                } else {
                    _state.update { it.copy(isLoading = false, error = "No digimons found") }
                }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message ?: "Unknown error") }
            }
        }
    }
}

sealed class DigimonListEvent {
    data class NavigateToDetails(val digimon: DigimonModel) : DigimonListEvent()
}