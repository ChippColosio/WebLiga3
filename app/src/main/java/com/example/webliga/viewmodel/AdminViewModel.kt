package com.example.webliga.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.webliga.data.adminGames
import com.example.webliga.model.AdminGame
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Calendar

sealed class AdminUiState {
    object Loading : AdminUiState()
    data class Success(val games: List<AdminGame>) : AdminUiState()
    data class Error(val message: String) : AdminUiState()
}

class AdminViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<AdminUiState>(AdminUiState.Loading)
    val uiState: StateFlow<AdminUiState> = _uiState.asStateFlow()

    init {
        fetchPopularGames()
    }

    fun fetchPopularGames() {
        viewModelScope.launch {
            _uiState.value = AdminUiState.Loading
            try {
                // Simulando uma chamada de API que buscaria dados reais
                // Em um cenário real, aqui usaríamos Retrofit ou Ktor
                delay(1500) 
                
                val now = Calendar.getInstance()
                val isBeforeNoon = now.get(Calendar.HOUR_OF_DAY) < 12
                
                // Filtramos ou priorizamos os jogos se for antes das 12h
                val processedGames = if (isBeforeNoon) {
                    adminGames.sortedByDescending { it.popularity }
                } else {
                    adminGames.sortedByDescending { it.popularity }.take(3) // Exemplo: menos jogos à tarde
                }

                _uiState.value = AdminUiState.Success(processedGames)
            } catch (e: Exception) {
                _uiState.value = AdminUiState.Error("Erro ao carregar jogos populares.")
            }
        }
    }
}
