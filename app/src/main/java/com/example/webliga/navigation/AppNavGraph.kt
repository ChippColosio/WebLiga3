package com.example.webliga.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.webliga.screens.AdminScreen
import com.example.webliga.screens.ClassificationScreen
import com.example.webliga.screens.CreateTeamScreen
import com.example.webliga.screens.LoginScreen
import com.example.webliga.screens.PresidentScreen
import com.example.webliga.screens.PredictionsScreen
import com.example.webliga.screens.RegisterScreen
import com.example.webliga.screens.StartScreen
import com.example.webliga.screens.TopScorersScreen
import com.example.webliga.screens.FirebasePrototypeScreen

object ScreenRoutes {
    const val Start = "start"
    const val Login = "login"
    const val Register = "register"
    const val CreateTeam = "create_team"
    const val Predictions = "predictions"
    const val President = "president"
    const val Classification = "classification"
    const val TopScorers = "top_scorers"
    const val Admin = "admin"
    const val FirebasePrototype = "firebase_prototype"
}

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ScreenRoutes.Start) {
        composable(ScreenRoutes.Start) {
            StartScreen(
                onLogin = { navController.navigate(ScreenRoutes.Login) },
                onRegister = { navController.navigate(ScreenRoutes.Register) }
            )
        }
        composable(ScreenRoutes.Login) {
            LoginScreen(
                onContinue = { navController.navigate(ScreenRoutes.CreateTeam) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(ScreenRoutes.Register) {
            RegisterScreen(onBack = { navController.popBackStack() })
        }
        composable(ScreenRoutes.CreateTeam) {
            CreateTeamScreen(
                onCreateTeam = { navController.navigate(ScreenRoutes.Predictions) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(ScreenRoutes.Predictions) {
            PredictionsScreen(
                onSuccess = { navController.navigate(ScreenRoutes.Classification) },
                onPresident = { navController.navigate(ScreenRoutes.President) },
                onTopScorers = { navController.navigate(ScreenRoutes.TopScorers) },
                onAdmin = { navController.navigate(ScreenRoutes.Admin) }
            )
        }
        composable(ScreenRoutes.President) {
            PresidentScreen(onBack = { navController.popBackStack() })
        }
        composable(ScreenRoutes.Classification) {
            ClassificationScreen(onBack = { navController.popBackStack() })
        }
        composable(ScreenRoutes.TopScorers) {
            TopScorersScreen(onBack = { navController.popBackStack() })
        }
        composable(ScreenRoutes.Admin) {
            AdminScreen(
                onBack = { navController.popBackStack() },
                onGoToFirebase = { navController.navigate(ScreenRoutes.FirebasePrototype) }
            )
        }
        composable(ScreenRoutes.FirebasePrototype) {
            FirebasePrototypeScreen(onBack = { navController.popBackStack() })
        }
    }
}
