package com.gamezone.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen() {
    val bg = MaterialTheme.colorScheme.background
    val onBg = MaterialTheme.colorScheme.onBackground

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)               // Fondo explícito
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Bienvenido a GameZone",
                style = MaterialTheme.typography.headlineMedium,
                color = onBg                 // Texto con color de contraste
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text("Top Juegos", style = MaterialTheme.typography.bodyLarge, color = onBg)
                Text("Novedades", style = MaterialTheme.typography.bodyLarge, color = onBg)
            }

            Button(onClick = { /* TODO */ }) {
                Text("Explorar juegos")
            }
        }
    }
}
