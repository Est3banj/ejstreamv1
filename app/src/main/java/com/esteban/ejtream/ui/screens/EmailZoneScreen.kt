package com.esteban.ejtream.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EmailZoneScreen() {
    var input by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxWidth().height(120.dp).background(MaterialTheme.colorScheme.primary))
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Bienvenido,", style = MaterialTheme.typography.bodyMedium)
            Text("Zona de Emails", style = MaterialTheme.typography.headlineSmall)
            OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            Button(onClick = { /* TODO: buscar PIN en el futuro */ }, modifier = Modifier.fillMaxWidth()) {
                Text("Buscar Pin")
            }
        }
    }
}