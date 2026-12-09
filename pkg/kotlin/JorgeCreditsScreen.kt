package com.jorge.mfe2x.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun JorgeCreditsScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Créditos", style = MaterialTheme.typography.headlineMedium)
        Text("Jorge's M:E2x foi feito através do Zalith Launcher.")
        Text("Zalith Launcher © ZalithLauncher contributors, licenciado sob GPLv3.")
        Text("Código-fonte original: github.com/ZalithLauncher/ZalithLauncher")
        Text("Baseado em PojavLauncher e nos projetos open source que o Zalith usa (LWJGL, OpenJDK, renderers).")
        Text("O código deste launcher também é open source sob GPLv3.")
        Spacer(Modifier.weight(1f))
        Button(onClick = onBack) { Text("Voltar") }
    }
}
