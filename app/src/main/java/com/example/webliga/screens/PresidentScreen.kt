package com.example.webliga.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.webliga.data.presidentPlayers
import com.example.webliga.model.PlayerConfirmStatus

@Composable
fun PresidentScreen(onBack: () -> Unit) {
    val confirmedCount = presidentPlayers.count { it.status == PlayerConfirmStatus.Confirmed }
    var isScalingMode by remember { mutableStateOf(false) }
    val selectedPlayers = remember { mutableStateListOf<String>() }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)) {
            Text("Área do Presidente", style = MaterialTheme.typography.titleLarge)
            Text(
                if (isScalingMode) "Selecione exatamente 5 jogadores (Titulares/Reservas)" 
                else "Acompanhe o status dos jogadores e escale o time para a rodada",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                if (!isScalingMode) {
                    Text("Total no Elenco: ${presidentPlayers.size}", style = MaterialTheme.typography.bodyLarge)
                    Text("Confirmados: $confirmedCount", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                } else {
                    Text("Escalando: ${selectedPlayers.size} de 5", 
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (selectedPlayers.size == 5) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(presidentPlayers) { player ->
                    val isSelected = selectedPlayers.contains(player.name)
                    val isConfirmed = player.status == PlayerConfirmStatus.Confirmed

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) 
                                MaterialTheme.colorScheme.primaryContainer 
                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                        ),
                        onClick = {
                            if (isScalingMode) {
                                if (isSelected) {
                                    selectedPlayers.remove(player.name)
                                } else if (selectedPlayers.size < 5) {
                                    selectedPlayers.add(player.name)
                                }
                            }
                        }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (isScalingMode) {
                                Checkbox(
                                    checked = isSelected,
                                    onCheckedChange = { checked ->
                                        if (checked) {
                                            if (selectedPlayers.size < 5) selectedPlayers.add(player.name)
                                        } else {
                                            selectedPlayers.remove(player.name)
                                        }
                                    },
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                            
                            Column(modifier = Modifier.weight(1f).padding(start = if (isScalingMode) 4.dp else 0.dp)) {
                                Text(player.name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                Text(
                                    if (isConfirmed) "Palpites entregues" else "Aguardando palpites",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isConfirmed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                                )
                            }
                            
                            Icon(
                                imageVector = if (isConfirmed) Icons.Default.CheckCircle else Icons.Default.HourglassTop,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                                tint = if (isConfirmed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                            )
                        }
                    }
                }
            }

            Column(modifier = Modifier.padding(top = 16.dp)) {
                if (!isScalingMode) {
                    Button(
                        onClick = { isScalingMode = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Escalar Time")
                    }
                } else {
                    Button(
                        onClick = { /* Enviar */ },
                        enabled = selectedPlayers.size == 5,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Confirmar Escalação (5/5)")
                    }
                    TextButton(
                        onClick = { isScalingMode = false; selectedPlayers.clear() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Cancelar")
                    }
                }

                TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                    Text("Voltar")
                }
            }
        }
    }
}
