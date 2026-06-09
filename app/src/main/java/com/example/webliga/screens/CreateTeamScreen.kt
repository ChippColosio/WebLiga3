package com.example.webliga.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.webliga.components.ShieldPreview
import com.example.webliga.data.availableColors
import com.example.webliga.data.availableShapes
import com.example.webliga.data.availableSymbols
import com.example.webliga.data.previewShield

@Composable
fun CreateTeamScreen(
    onCreateTeam: () -> Unit,
    onBack: () -> Unit
) {
    val teamName = remember { mutableStateOf("") }
    val shield = remember { mutableStateOf(previewShield) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Crie seu time", style = MaterialTheme.typography.titleLarge)
            Text(
                "Personalize seu escudo e dê identidade ao seu clube",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            ShieldPreview(selection = shield.value, modifier = Modifier.padding(vertical = 16.dp))

            Text("Cor principal", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                availableColors.forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(color, CircleShape)
                            .border(
                                width = if (shield.value.color == color) 3.dp else 1.dp,
                                color = if (shield.value.color == color) MaterialTheme.colorScheme.primary else Color.LightGray,
                                shape = CircleShape
                            )
                            .clickable { shield.value = shield.value.copy(color = color) }
                    )
                }
            }

            Text("Cor do símbolo/faixa", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                listOf(Color.White, Color.Black, Color.Yellow, Color.Red).forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(color, CircleShape)
                            .border(
                                width = if (shield.value.symbolColor == color) 3.dp else 1.dp,
                                color = if (shield.value.symbolColor == color) MaterialTheme.colorScheme.primary else Color.LightGray,
                                shape = CircleShape
                            )
                            .clickable { shield.value = shield.value.copy(symbolColor = color) }
                    )
                }
            }

            Text("Forma do escudo", style = MaterialTheme.typography.titleMedium)
            Row(modifier = Modifier.padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                availableShapes.forEach { shape ->
                    val shapeName = when (shape) {
                        is com.example.webliga.model.ShieldShape.Circle -> "Círculo"
                        is com.example.webliga.model.ShieldShape.Diamond -> "Losango"
                        is com.example.webliga.model.ShieldShape.InvertedTriangle -> "Triângulo"
                    }
                    Button(onClick = { shield.value = shield.value.copy(shape = shape) }) {
                        Text(shapeName)
                    }
                }
            }

            Text("Símbolo", style = MaterialTheme.typography.titleMedium)
            Row(modifier = Modifier.padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                availableSymbols.forEach { symbol ->
                    val symbolName = when (symbol) {
                        is com.example.webliga.model.ShieldSymbol.Cross -> "Cruz"
                        is com.example.webliga.model.ShieldSymbol.XMark -> "X"
                        is com.example.webliga.model.ShieldSymbol.DiagonalStripe -> "Faixa"
                    }
                    Button(onClick = { shield.value = shield.value.copy(symbol = symbol) }) {
                        Text(symbolName)
                    }
                }
            }

            OutlinedTextField(
                value = teamName.value,
                onValueChange = { teamName.value = it },
                label = { Text("Nome do time") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            )

            Button(onClick = onCreateTeam, modifier = Modifier.fillMaxWidth()) {
                Text("Criar time")
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Voltar")
            }
        }
    }
}
