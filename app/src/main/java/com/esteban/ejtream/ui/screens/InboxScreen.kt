package com.esteban.ejtream.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InboxScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Inbox", style = MaterialTheme.typography.headlineSmall)
        ElevatedCard {
            Column(Modifier.padding(16.dp)) {
                Text("No tienes mensajes nuevos", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}