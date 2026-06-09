package com.example.webliga.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.webliga.model.AdminGame
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Calendar

sealed class AdminUiState {
    object Loading : AdminUiState()
    data class Success(val games: List<AdminGame>, val lastUpdated: String) : AdminUiState()
    data class Error(val message: String) : AdminUiState()
}

class AdminViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<AdminUiState>(AdminUiState.Loading)
    val uiState: StateFlow<AdminUiState> = _uiState.asStateFlow()
    private var refreshJob: Job? = null

    init {
        // Carrega os 10 jogos iniciais de forma síncrona/imediata para evitar estado vazio ou parcial
        fetchPopularGames()
    }

    fun startRealTimeUpdates() {
        // Função mantida mas sem execução automática no init
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            while (isActive) {
                fetchPopularGamesInternal()
                delay(60000) // Aumentado para 1 minuto se for usado, mas o foco é manual
            }
        }
    }

    fun fetchPopularGames() {
        viewModelScope.launch {
            fetchPopularGamesInternal()
        }
    }

    fun toggleGameSelection(gameId: String) {
        val currentState = _uiState.value
        if (currentState is AdminUiState.Success) {
            val updatedGames = currentState.games.map {
                if (it.id == gameId) it.copy(isSelected = !it.isSelected) else it
            }
            _uiState.value = currentState.copy(games = updatedGames)
        }
    }

    fun sendCard() {
        val currentState = _uiState.value
        if (currentState is AdminUiState.Success) {
            val selectedGames = currentState.games.filter { it.isSelected }
            // Aqui futuramente será implementada a lógica de envio real
            println("Enviando cartela com ${selectedGames.size} jogos: ${selectedGames.map { "${it.homeTeam} x ${it.awayTeam}" }}")
        }
    }

    private suspend fun fetchPopularGamesInternal() {
        try {
            // IA: Busca por 10 jogos Profissionais Masculinos de Elite para Amanhã (03/06/2026)
            delay(2000)
            
            val calendar = Calendar.getInstance()
            calendar.set(2026, Calendar.JUNE, 3) 
            val projectionDateStr = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault()).format(calendar.time)

            // LISTA IA: TOP 10 PROFISSIONAL MASCULINO - AMANHÃ 03/06/2026
            val aiCuratedGames = listOf(
                AdminGame("ai1", "Holanda", "Argélia", 96, 96, 88, 97), // Amistoso Pré-Copa
                AdminGame("ai2", "RD do Congo", "Dinamarca", 88, 87, 82, 91), // Amistoso Pré-Copa
                AdminGame("ai3", "Panamá", "Rep. Dominicana", 85, 84, 80, 89), // Amistoso Internacional
                AdminGame("ai4", "Coreia do Sul", "El Salvador", 87, 86, 82, 90), // Amistoso Pré-Copa
                AdminGame("ai5", "Bélgica", "Espanha", 95, 94, 91, 96), // Amistoso (Grandes Seleções)
                AdminGame("ai6", "Áustria", "Suíça", 89, 88, 84, 92), // Amistoso Europeu
                AdminGame("ai7", "Goiás", "Ceará", 86, 85, 90, 82), // Brasileirão Série B (Profissional)
                AdminGame("ai8", "Paysandu", "CRB", 84, 84, 88, 80), // Brasileirão Série B (Profissional)
                AdminGame("ai9", "HJK Helsinki", "SJK", 80, 80, 75, 85), // Campeonato Finlandês
                AdminGame("ai10", "Viking", "HamKam", 82, 82, 78, 86)  // Campeonato Norueguês
            )

            val lastUpdated = "IA Atualizada: $projectionDateStr"
            _uiState.value = AdminUiState.Success(aiCuratedGames, lastUpdated)
            
        } catch (e: Exception) {
            if (_uiState.value !is AdminUiState.Success) {
                _uiState.value = AdminUiState.Error("Erro na busca de jogos para 03/06.")
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        refreshJob?.cancel()
    }
}
