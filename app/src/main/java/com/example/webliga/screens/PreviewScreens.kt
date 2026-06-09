package com.example.webliga.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.webliga.ui.theme.WebLigaTheme

@Preview(showBackground = true)
@Composable
fun StartScreenPreview() {
    WebLigaTheme {
        StartScreen(onLogin = {}, onRegister = {})
    }
}

@Preview(showBackground = true)
@Composable
fun CreateTeamScreenPreview() {
    WebLigaTheme {
        CreateTeamScreen(onCreateTeam = {}, onBack = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PredictionsScreenPreview() {
    WebLigaTheme {
        PredictionsScreen(onSuccess = {}, onPresident = {}, onTopScorers = {}, onAdmin = {})
    }
}
