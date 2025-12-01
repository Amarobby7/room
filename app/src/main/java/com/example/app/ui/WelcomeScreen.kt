package com.example.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WelcomeScreen(
    onChangePassword: () -> Unit
) {
    Column(Modifier.padding(24.dp)) {
        Text("¡Bienvenido!", style = MaterialTheme.typography.headlineMedium)

        Button(
            onClick = onChangePassword,
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Text("Cambiar contraseña")
        }
    }
}
