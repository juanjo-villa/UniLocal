package com.example.unilocall

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.unilocall.ui.theme.UniLocallTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UniLocallTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        // Pantalla Login
        composable("login") {
            LoginScreen(
                onLoginClick = { /* Aquí pondrás la lógica de login */ },
                onRegisterClick = { navController.navigate("register") },
                onForgotPasswordClick = { navController.navigate("forgot") }
            )
        }

        // Pantalla Registro
        composable("register") {
            RegisterScreen(
                onBackClick = { navController.popBackStack() },
                onRegisterClick = { navController.popBackStack() }, // Vuelve al login después de registrarse
                onLoginClick = { navController.popBackStack() }
            )
        }

        // Pantalla Recuperar Contraseña
        composable("forgot") {
            ForgotPasswordScreen { navController.popBackStack() }
        }
    }
}
