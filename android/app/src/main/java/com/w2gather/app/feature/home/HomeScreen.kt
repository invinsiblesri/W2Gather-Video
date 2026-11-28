package com.w2gather.app.feature.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(nav: NavHostController) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("W2Gather", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(8.dp))
        Text("Native Android movie player & Watch Together", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { nav.navigate("library") }, Modifier.weight(1f)) { Text("Library") }
            Button(onClick = { nav.navigate("onlineurl") }, Modifier.weight(1f)) { Text("Play URL") }
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = { nav.navigate("watchtogether") }, Modifier.weight(1f)) { Text("Offline Room") }
            OutlinedButton(onClick = { nav.navigate("watchtogether") }, Modifier.weight(1f)) { Text("Online Room") }
        }
        Spacer(Modifier.height(24.dp))
        Text("Continue Watching", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("No recent movies yet")
                Text("Pick a local file or paste a URL to start", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
