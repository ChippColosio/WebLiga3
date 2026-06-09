package com.example.webliga.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.webliga.viewmodel.AdminUiState
import com.example.webliga.viewmodel.AdminViewModel

@Composable
fun AdminScreen(onBack: () -> Unit, onGoToFirebase: () -> Unit = {}, viewModel: AdminViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)) {
            Text("Projetar Cartela de Amanhã", style = MaterialTheme.typography.titleLarge)
            Text(
                "Selecione 5 dos 10 jogos mais populares do SofaScore para gerar a cartela oficial.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            Box(modifier = Modifier.weight(1f)) {
                when (val state = uiState) {
                    is AdminUiState.Loading -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }
                    is AdminUiState.Success -> {
                        val selectedCount = state.games.count { it.isSelected }
                        Column {
                            Text(
                                state.lastUpdated,
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(4.dp), 
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth(),
                                contentPadding = PaddingValues(bottom = 8.dp)
                            ) {
                                items(state.games) { game ->
                                    Card(
                                        modifier = Modifier.fillMaxWidth(),
                                        onClick = { viewModel.toggleGameSelection(game.id) }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Checkbox(
                                                checked = game.isSelected,
                                                onCheckedChange = { viewModel.toggleGameSelection(game.id) },
                                                modifier = Modifier.padding(end = 4.dp)
                                            )
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    "${game.homeTeam} x ${game.awayTeam}", 
                                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                                    fontWeight = FontWeight.Bold,
                                                    maxLines = 1
                                                )
                                                Text(
                                                    "Popularidade: ${game.sofascorePopularity}%", 
                                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = { viewModel.sendCard() },
                                modifier = Modifier.fillMaxWidth().height(44.dp),
                                enabled = selectedCount == 5
                            ) {
                                Text("Enviar Cartela para Presidentes", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                    is AdminUiState.Error -> {
                        Text(state.message, color = MaterialTheme.colorScheme.error)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { viewModel.fetchPopularGames() }, 
                modifier = Modifier.fillMaxWidth().height(40.dp)
            ) {
                Text("Sincronizar dados por IA", style = MaterialTheme.typography.bodyMedium)
            }
            TextButton(onClick = onGoToFirebase, modifier = Modifier.fillMaxWidth().height(36.dp)) {
                Text("Protótipo Firebase (Escrita/Leitura)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.tertiary)
            }
            TextButton(
                onClick = onBack, 
                modifier = Modifier.fillMaxWidth().height(36.dp)
            ) {
                Text("Voltar", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun PopularityItem(label: String, value: Int?) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text("${value ?: 0}%", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
    }
}
