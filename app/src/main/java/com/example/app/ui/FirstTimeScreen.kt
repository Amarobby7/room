package com.example.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FirstTimeScreen(
    onSavePassword: (String) -> Unit
) {
    var pass by remember { mutableStateOf("") }

    Column(Modifier.padding(24.dp)) {
        Text("Crea tu contraseña:", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { onSavePassword(pass) },
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Text("Guardar y continuar")
        }
    }
}
