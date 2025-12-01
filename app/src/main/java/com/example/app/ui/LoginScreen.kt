package com.example.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    onValidate: (String) -> Unit
) {
    var pass by remember { mutableStateOf("") }

    Column(Modifier.padding(24.dp)) {
        Text("Ingresa tu contraseña:", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { onValidate(pass) },
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Text("Entrar")
        }
    }
}
