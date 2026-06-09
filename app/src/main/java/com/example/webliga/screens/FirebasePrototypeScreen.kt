package com.example.webliga.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.webliga.viewmodel.FirebaseViewModel

@Composable
fun FirebasePrototypeScreen(onBack: () -> Unit, viewModel: FirebaseViewModel = viewModel()) {
    val dbState by viewModel.dbState.collectAsState()
    val isSaving by viewModel.isSaving.collectAsState()
    var teamInput by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Protótipo Firebase", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(
                "Exemplo de escrita e leitura em tempo real para o protótipo.",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Seção 1: Escrita no Banco
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("1. Escrita (Gravar no Banco)", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = teamInput,
                        onValueChange = { teamInput = it },
                        label = { Text("Nome do Time") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { 
                            viewModel.saveTeamToFirebase(teamInput)
                            teamInput = ""
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = teamInput.isNotBlank() && !isSaving
                    ) {
                        if (isSaving) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp)
                        } else {
                            Text("Salvar no Firebase")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Seção 2: Leitura do Banco
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("2. Leitura (Tempo Real)", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    if (dbState.teamName.isBlank()) {
                        Text("Nenhum time registrado no banco ainda.", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                    } else {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .background(Color.Green, MaterialTheme.shapes.small)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Time no Banco:", style = MaterialTheme.typography.labelSmall)
                        }
                        Text(
                            dbState.teamName, 
                            style = MaterialTheme.typography.headlineSmall, 
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "Sincronizado às: ${dbState.lastUpdated}", 
                            style = MaterialTheme.typography.labelExtraSmall,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Voltar ao Menu")
            }
        }
    }
}
