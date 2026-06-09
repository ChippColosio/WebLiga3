package com.example.webliga.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FirebaseData(
    val teamName: String = "",
    val lastUpdated: String = ""
)

class FirebaseViewModel : ViewModel() {
    // Simulação do Firestore: Um StateFlow que representa um documento no banco
    private val _dbState = MutableStateFlow(FirebaseData())
    val dbState: StateFlow<FirebaseData> = _dbState.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    fun saveTeamToFirebase(name: String) {
        viewModelScope.launch {
            _isSaving.value = true
            
            // Simula latência de rede do Firebase
            delay(1500)
            
            val sdf = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault())
            val now = sdf.format(java.util.Date())
            
            // Atualiza o "banco de dados" simulado
            _dbState.value = FirebaseData(
                teamName = name,
                lastUpdated = now
            )
            
            _isSaving.value = false
        }
    }
}
