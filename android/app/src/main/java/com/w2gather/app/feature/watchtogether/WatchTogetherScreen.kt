package com.w2gather.app.feature.watchtogether

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WatchTogetherScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Watch Together", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text("Offline (local Wi-Fi) and Online rooms", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(16.dp))
        Button(onClick = {}) { Text("Create Offline Room") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = {}) { Text("Create Online Room") }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = {}) { Text("Join Room") }
    }
}