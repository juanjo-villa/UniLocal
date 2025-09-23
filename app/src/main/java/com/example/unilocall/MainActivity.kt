package com.example.unilocall

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.unilocal.ui.screens.CreatePlaceScreen
import com.example.unilocal.ui.screens.EditProfileScreen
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
                onLoginClick = { navController.navigate("profile") }, // Va al perfil después de login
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

        // Pantalla Perfil
        composable("profile") {
            ProfileScreen(
                onEditProfileClick = { navController.navigate("editProfile") },
                onCreatePlaceClick = { navController.navigate("createPlace") },
                onLogoutClick = {
                    navController.popBackStack("login", inclusive = false)
                }
            )
        }

        // Pantalla Editar Perfil
        composable("editProfile") {
            EditProfileScreen(
                onBack = { navController.popBackStack() },
                onSave = { navController.popBackStack() } // Regresa al perfil tras guardar
            )
        }

        // Pantalla Crear Lugar
        composable("createPlace") {
            CreatePlaceScreen(
                onBack = { navController.popBackStack() },
                onSave = { navController.popBackStack() } // Regresa al perfil tras guardar
            )
        }
    }
}
