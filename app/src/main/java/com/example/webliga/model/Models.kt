package com.example.webliga.model

import androidx.compose.ui.graphics.Color

sealed class ShieldShape {
    object Circle : ShieldShape()
    object Diamond : ShieldShape()
    object InvertedTriangle : ShieldShape()
}

sealed class ShieldSymbol {
    object Cross : ShieldSymbol()
    object XMark : ShieldSymbol()
    object DiagonalStripe : ShieldSymbol()
}

data class ShieldSelection(
    val color: Color,
    val shape: ShieldShape,
    val symbol: ShieldSymbol,
    val symbolColor: Color = Color.White
)

data class PredictionGame(
    val homeTeam: String,
    val awayTeam: String,
    val homeScore: Int = 0,
    val awayScore: Int = 0
)

enum class PlayerConfirmStatus {
    Confirmed,
    Pending
}

data class PlayerStatus(
    val name: String,
    val status: PlayerConfirmStatus
)

data class TeamStanding(
    val position: Int,
    val teamName: String,
    val shield: ShieldSelection,
    val matches: Int,
    val wins: Int,
    val draws: Int,
    val losses: Int,
    val goalDifference: Int,
    val goalsFor: Int,
    val goalsAgainst: Int,
    val form: List<String>, // "W", "D", "L"
    val points: Int
)

data class AdminGame(
    val id: String,
    val homeTeam: String,
    val awayTeam: String,
    val popularity: Int,
    val sofascorePopularity: Int? = null,
    val globoEsportePopularity: Int? = null,
    val bet365Popularity: Int? = null,
    val isSelected: Boolean = false
)

data class TopScorer(
    val name: String,
    val team: String,
    val goals: Int
)
