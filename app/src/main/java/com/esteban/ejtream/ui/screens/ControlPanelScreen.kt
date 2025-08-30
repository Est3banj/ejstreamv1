package com.esteban.ejtream.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ControlPanelScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Ejstream Distribuidor da la bienvenida a,", style = MaterialTheme.typography.bodyMedium)
        Text("Ej Store", style = MaterialTheme.typography.headlineSmall)
        ElevatedCard {
            Column(Modifier.padding(16.dp)) {
                Text("Tus Servicios adquiridos/Activos", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Text("Ejemplo: Crunchyroll - ID 130461 - WhatsApp", style = MaterialTheme.typography.bodyMedium)
            }
        }
        ElevatedCard {
            Column(Modifier.padding(16.dp)) {
                Text("Tus Servicios Reportados", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Text("Estado: (SI/NO) · Plataforma: Netflix · Respuesta: garantía entregada", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}