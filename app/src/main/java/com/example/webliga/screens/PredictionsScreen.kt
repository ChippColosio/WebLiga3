package com.example.webliga.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.webliga.components.ScoreSelector
import com.example.webliga.data.predictionGames
import com.example.webliga.model.PredictionGame

@Composable
fun PredictionsScreen(
    onSuccess: () -> Unit,
    onPresident: () -> Unit,
    onTopScorers: () -> Unit,
    onAdmin: () -> Unit
) {
    val predictions = remember { mutableStateListOf<PredictionGame>().apply { addAll(predictionGames) } }
    val snackbarHostState = remember { SnackbarHostState() }
    val confirmed = remember { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Palpites da Rodada", style = MaterialTheme.typography.titleLarge)
                Text(
                    "Escolha o placar exato dos jogos",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                predictions.take(5).forEachIndexed { index, match ->
                    ScoreSelector(
                        homeTeam = match.homeTeam,
                        awayTeam = match.awayTeam,
                        homeScore = match.homeScore,
                        awayScore = match.awayScore,
                        onHomeChange = { value -> predictions[index] = match.copy(homeScore = value) },
                        onAwayChange = { value -> predictions[index] = match.copy(awayScore = value) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column {
                Button(
                    onClick = {
                        confirmed.value = true
                        onSuccess()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Text("Confirmar palpites")
                }

                TextButton(onClick = onPresident, modifier = Modifier.fillMaxWidth()) {
                    Text("Ir para Presidente")
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(onClick = onTopScorers) {
                        Text("Artilharia")
                    }
                    OutlinedButton(onClick = onAdmin) {
                        Text("Jogos do Dia")
                    }
                }
            }

            SnackbarHost(hostState = snackbarHostState, modifier = Modifier.padding(top = 12.dp))
            if (confirmed.value) {
                LaunchedEffect(snackbarHostState) {
                    snackbarHostState.showSnackbar("Palpites confirmados com sucesso")
                }
            }
        }
    }
}
