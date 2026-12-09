package com.jorge.mfe2x.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Tela inicial do Jorge's M:E2x. Sem dependência interna do Zalith: ligue os callbacks na navegação dele. */
@Composable
fun JorgeHomeScreen(
    playerName: String,
    onPlay: () -> Unit,
    onAccounts: () -> Unit,
    onSettings: () -> Unit,
    onCredits: () -> Unit,
) {
    val bg = Brush.verticalGradient(listOf(Color(0xFF0B1F14), Color(0xFF123524), Color(0xFF1B5E3A)))
    Box(Modifier.fillMaxSize().background(bg)) {
        Column(
            Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Jorge's M:E2x", fontSize = 40.sp, fontWeight = FontWeight.Black, color = Color.White)
            Text("Minecraft Java • Modo FPS máximo", fontSize = 14.sp, color = Color(0xFFB7F5CE))
            Spacer(Modifier.height(8.dp))
            Text("Jogador: $playerName", fontSize = 13.sp, color = Color.White.copy(alpha = .8f))
            Spacer(Modifier.height(28.dp))
            Button(onClick = onPlay, modifier = Modifier.fillMaxWidth(.6f).height(56.dp)) {
                Text("▶  JOGAR", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = onAccounts) { Text("Contas", color = Color.White) }
                OutlinedButton(onClick = onSettings) { Text("Configurações", color = Color.White) }
                OutlinedButton(onClick = onCredits) { Text("Créditos", color = Color.White) }
            }
        }
        Text(
            "Feito através do Zalith Launcher",
            modifier = Modifier.align(Alignment.BottomCenter).padding(12.dp),
            fontSize = 11.sp, color = Color.White.copy(alpha = .6f)
        )
    }
}
