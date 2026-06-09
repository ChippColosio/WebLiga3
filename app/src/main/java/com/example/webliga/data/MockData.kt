package com.example.webliga.data

import androidx.compose.ui.graphics.Color
import com.example.webliga.model.AdminGame
import com.example.webliga.model.PlayerConfirmStatus
import com.example.webliga.model.PlayerStatus
import com.example.webliga.model.PredictionGame
import com.example.webliga.model.ShieldSelection
import com.example.webliga.model.ShieldShape
import com.example.webliga.model.ShieldSymbol
import com.example.webliga.model.TopScorer
import com.example.webliga.model.TeamStanding

val availableColors = listOf(
    Color(0xFF1E5A31),
    Color(0xFF2D5D9A),
    Color(0xFFF2A33A),
    Color(0xFF824F95)
)

val availableShapes = listOf(ShieldShape.Circle, ShieldShape.Diamond, ShieldShape.InvertedTriangle)
val availableSymbols = listOf(ShieldSymbol.Cross, ShieldSymbol.XMark, ShieldSymbol.DiagonalStripe)

val previewShield = ShieldSelection(
    color = availableColors.first(),
    shape = availableShapes.first(),
    symbol = availableSymbols.first()
)

val predictionGames = listOf(
    PredictionGame("Palmeiras", "Corinthians"),
    PredictionGame("Fluminense", "Flamengo"),
    PredictionGame("Atlético Mineiro", "Cruzeiro"),
    PredictionGame("Grêmio", "Internacional"),
    PredictionGame("Botafogo", "Vasco")
)

val presidentPlayers = listOf(
    PlayerStatus("Ana Porto", PlayerConfirmStatus.Confirmed),
    PlayerStatus("Bruno Santos", PlayerConfirmStatus.Pending),
    PlayerStatus("Camila Reis", PlayerConfirmStatus.Confirmed),
    PlayerStatus("Diego Costa", PlayerConfirmStatus.Pending),
    PlayerStatus("Eduarda Lima", PlayerConfirmStatus.Confirmed),
    PlayerStatus("Fernando Silva", PlayerConfirmStatus.Confirmed),
    PlayerStatus("Gabriel Souza", PlayerConfirmStatus.Pending),
    PlayerStatus("Helena Silva", PlayerConfirmStatus.Confirmed)
)

val standingsData = listOf(
    TeamStanding(1, "Dragões de Fogo", ShieldSelection(Color(0xFFB22222), ShieldShape.Diamond, ShieldSymbol.Cross, Color.White), 16, 10, 5, 1, 13, 26, 13, listOf("W", "W", "D", "D", "D"), 35),
    TeamStanding(2, "Estrela do Norte", ShieldSelection(Color(0xFF1E90FF), ShieldShape.Circle, ShieldSymbol.DiagonalStripe, Color.Yellow), 15, 9, 4, 2, 15, 28, 13, listOf("W", "W", "D", "W", "D"), 31),
    TeamStanding(3, "Guerreiros do Vale", ShieldSelection(Color(0xFF2E8B57), ShieldShape.InvertedTriangle, ShieldSymbol.XMark, Color.Black), 16, 9, 3, 4, 6, 27, 21, listOf("W", "W", "L", "D", "W"), 30),
    TeamStanding(4, "Fênix Dourada", ShieldSelection(Color(0xFFFFD700), ShieldShape.Diamond, ShieldSymbol.DiagonalStripe, Color.Red), 16, 7, 3, 6, 4, 22, 18, listOf("L", "W", "D", "L", "L"), 24),
    TeamStanding(5, "Tubarões da Costa", ShieldSelection(Color(0xFF4B0082), ShieldShape.Circle, ShieldSymbol.Cross, Color.Cyan), 16, 7, 3, 6, 4, 21, 17, listOf("L", "W", "D", "L", "D"), 24),
    TeamStanding(6, "Lobos da Neve", ShieldSelection(Color(0xFFE0FFFF), ShieldShape.InvertedTriangle, ShieldSymbol.XMark, Color.DarkGray), 16, 7, 2, 7, 2, 19, 17, listOf("W", "L", "L", "W", "D"), 23),
    TeamStanding(7, "Relâmpago Azul", ShieldSelection(Color(0xFF0000CD), ShieldShape.Diamond, ShieldSymbol.DiagonalStripe, Color.Yellow), 16, 6, 4, 6, 1, 20, 19, listOf("D", "W", "L", "D", "W"), 22),
    TeamStanding(8, "Leões do Deserto", ShieldSelection(Color(0xFFEDC9AF), ShieldShape.Circle, ShieldSymbol.Cross, Color(0xFF8B4513)), 16, 6, 3, 7, -2, 18, 20, listOf("L", "L", "W", "W", "L"), 21),
    TeamStanding(9, "Panteras Negras", ShieldSelection(Color(0xFF000000), ShieldShape.InvertedTriangle, ShieldSymbol.DiagonalStripe, Color.LightGray), 16, 5, 5, 6, 0, 15, 15, listOf("D", "D", "D", "W", "L"), 20),
    TeamStanding(10, "Águias das Alturas", ShieldSelection(Color(0xFF8B4513), ShieldShape.Diamond, ShieldSymbol.XMark, Color.White), 16, 5, 4, 7, -3, 17, 20, listOf("W", "D", "L", "L", "D"), 19),
    TeamStanding(11, "Vanguarda Solar", ShieldSelection(Color(0xFFFF8C00), ShieldShape.Circle, ShieldSymbol.Cross, Color.White), 16, 5, 3, 8, -4, 16, 20, listOf("L", "L", "W", "D", "L"), 18),
    TeamStanding(12, "Titãs do Oceano", ShieldSelection(Color(0xFF008080), ShieldShape.InvertedTriangle, ShieldSymbol.DiagonalStripe, Color(0xFFC0C0C0)), 16, 4, 6, 6, -5, 14, 19, listOf("D", "D", "W", "L", "D"), 18),
    TeamStanding(13, "Lendas do Asfalto", ShieldSelection(Color(0xFF696969), ShieldShape.Diamond, ShieldSymbol.XMark, Color.Green), 16, 4, 5, 7, -6, 13, 19, listOf("L", "W", "D", "D", "L"), 17),
    TeamStanding(14, "Cavalaria Real", ShieldSelection(Color(0xFFB8860B), ShieldShape.Circle, ShieldSymbol.Cross, Color(0xFF00008B)), 16, 4, 4, 8, -7, 15, 22, listOf("W", "L", "L", "L", "W"), 16),
    TeamStanding(15, "Sombra do Eclipse", ShieldSelection(Color(0xFF483D8B), ShieldShape.InvertedTriangle, ShieldSymbol.DiagonalStripe, Color.Magenta), 16, 3, 6, 7, -8, 12, 20, listOf("D", "D", "L", "D", "D"), 15),
    TeamStanding(16, "Sentinelas da Selva", ShieldSelection(Color(0xFF228B22), ShieldShape.Diamond, ShieldSymbol.XMark, Color(0xFFFFA500)), 16, 3, 5, 8, -9, 14, 23, listOf("L", "D", "W", "L", "L"), 14),
    TeamStanding(17, "Império de Gelo", ShieldSelection(Color(0xFFB0E0E6), ShieldShape.Circle, ShieldSymbol.Cross, Color.White), 16, 3, 4, 9, -10, 11, 21, listOf("L", "L", "L", "W", "D"), 13),
    TeamStanding(18, "Piratas do Porto", ShieldSelection(Color(0xFF800000), ShieldShape.InvertedTriangle, ShieldSymbol.DiagonalStripe, Color.White), 16, 2, 6, 8, -12, 10, 22, listOf("D", "D", "L", "L", "L"), 12),
    TeamStanding(19, "Alquimistas", ShieldSelection(Color(0xFF9370DB), ShieldShape.Diamond, ShieldSymbol.XMark, Color(0xFFFFD700)), 16, 2, 5, 9, -15, 9, 24, listOf("L", "D", "L", "D", "L"), 11),
    TeamStanding(20, "Guardas da Fronteira", ShieldSelection(Color(0xFF2F4F4F), ShieldShape.Circle, ShieldSymbol.Cross, Color(0xFF00FF00)), 16, 1, 4, 11, -20, 7, 27, listOf("L", "L", "L", "L", "D"), 7)
)

val topScorersData = listOf(
    TopScorer("Lucas Silva", "Dragões de Fogo", 8),
    TopScorer("Marina Costa", "Estrela do Norte", 7),
    TopScorer("Gustavo Melo", "Guerreiros do Vale", 6),
    TopScorer("Paula Torres", "Fênix Dourada", 5),
    TopScorer("Renan Alves", "Tubarões da Costa", 5)
)

val adminGames = listOf(
    AdminGame("1", "Freiburg", "Aston Villa", 96, 98, 92, 97),
    AdminGame("2", "Flamengo", "Estudiantes", 94, 95, 96, 92),
    AdminGame("3", "Palmeiras", "Cerro Porteño", 92, 91, 94, 90),
    AdminGame("4", "Vitória", "Bahia", 89, 88, 92, 87),
    AdminGame("5", "Fortaleza", "Sport", 87, 85, 90, 86),
    AdminGame("6", "Ilves", "Inter Turku", 45, 48, 30, 58),
    AdminGame("7", "Al-Khaleej", "Al-Ahli Saudi", 65, 70, 40, 85)
)
