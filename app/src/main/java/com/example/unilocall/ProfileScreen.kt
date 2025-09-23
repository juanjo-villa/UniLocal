package com.example.unilocall

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onEditProfileClick: () -> Unit,
    onCreatePlaceClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Perfil", color = Color(0xFFA36000)) },
                navigationIcon = {
                    IconButton(onClick = { /* Si quieres regresar a otra pantalla */ }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            // Avatar con iniciales
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(Color(0xFFA36000), shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "MG", // Iniciales del usuario
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Nombre y usuario
            Text("María García", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("@maria_garcia", fontSize = 14.sp, color = Color.Gray)
            Text("Bogotá, Colombia", fontSize = 14.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(12.dp))

            // Botón Editar Perfil
            Button(
                onClick = onEditProfileClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFA36000))
            ) {
                Text("Editar perfil", color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Estadísticas
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ProfileStat("12", "Lugares creados")
                ProfileStat("45", "Reseñas")
                ProfileStat("28", "Favoritos")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Botón Crear Lugar
            Button(
                onClick = onCreatePlaceClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B5E00))
            ) {
                Text("Crear Lugar", color = Color.White)
            }

            Spacer(modifier = Modifier.weight(1f))

            // Botón Cerrar sesión
            OutlinedButton(
                onClick = onLogoutClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFD32F2F))
            ) {
                Text("Cerrar sesión")
            }
        }
    }
}

@Composable
fun ProfileStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFFA36000))
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }
}
