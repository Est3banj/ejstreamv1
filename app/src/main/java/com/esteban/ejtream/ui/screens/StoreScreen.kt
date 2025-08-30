package com.esteban.ejtream.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.esteban.ejtream.domain.usecases.GetProductsUseCase
import com.esteban.ejtream.ui.theme.PrimaryPurple
import com.esteban.ejtream.ui.theme.SuccessGreen

@Composable
fun StoreScreen(getProducts: GetProductsUseCase) {
    var query by remember { mutableStateOf("") }
    val products = remember(query) { getProducts(query) }

    Column(Modifier.fillMaxSize()) {
        HeaderBalance()
        Spacer(Modifier.height(16.dp))
        SearchBar(query) { query = it }
        Spacer(Modifier.height(8.dp))
        Text("Tienda", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(Modifier.height(8.dp))
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(products) { p ->
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        // Logo placeholder
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(MaterialTheme.shapes.medium)
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(p.name, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                            Text("${p.screens} Pantalla(s) · ${p.days} Día(s)", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(horizontalAlignment = Alignment.End) {
                            Text(String.format("%.2f", p.price), color = MaterialTheme.colorScheme.primary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text("${p.available} Disponible(s)", color = SuccessGreen)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderBalance() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PrimaryPurple)
            .padding(16.dp)
    ) {
        ElevatedCard(shape = MaterialTheme.shapes.extraLarge, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Text("Tu Disponible,", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("120,442.233.00", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    }
                    FilledTonalButton(onClick = { /* TODO: acción para añadir saldo futura */ }) {
                        Text("+ Añadir Saldo")
                    }
                }
                Divider(Modifier.padding(vertical = 12.dp))
                Text("Pasarelas de Pago", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(12.dp))
                OutlinedButton(onClick = { /* TODO: Recarga a un clic */ }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text("RECARGA A UN CLIC")
                }
            }
        }
    }
}

@Composable
private fun SearchBar(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text("Buscar por Plataforma o Servicio") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        singleLine = true
    )
}