package com.esteban.ejtream

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import androidx.compose.foundation.layout.padding
import com.esteban.ejtream.data.repository.impl.InMemoryProductRepository
import com.esteban.ejtream.domain.usecases.GetProductsUseCase
import com.esteban.ejtream.ui.screens.*
import com.esteban.ejtream.ui.theme.EjtreamTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val repo = remember { InMemoryProductRepository() }
            val getProducts = remember { GetProductsUseCase(repo) }
            EjtreamTheme {
                val navController = rememberNavController()
                val tabs = listOf(
                    BottomTab("control", "Panel de Control", Icons.Outlined.Dashboard),
                    BottomTab("store", "Tienda VIP", Icons.Outlined.ShoppingCart),
                    BottomTab("inbox", "Inbox", Icons.Outlined.MailOutline),
                    BottomTab("whatsapp", "WhatsApp", Icons.Outlined.Chat)
                )
                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            val currentRoute = navController.currentBackStackEntry?.destination?.route
                            tabs.forEach { tab ->
                                NavigationBarItem(
                                    selected = currentRoute == tab.route,
                                    onClick = {
                                        if (tab.route == "whatsapp") {
                                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/"))
                                            startActivity(intent)
                                        } else {
                                            navController.navigate(tab.route) {
                                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    },
                                    icon = { Icon(tab.icon, contentDescription = tab.label) },
                                    label = { Text(tab.label) }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(navController, startDestination = "store", modifier = androidx.compose.ui.Modifier.padding(innerPadding)) {
                        composable("login") { LoginScreen(onLogin = { navController.navigate("control") }) }
                        composable("control") { ControlPanelScreen() }
                        composable("store") { StoreScreen(getProducts) }
                        composable("email") { EmailZoneScreen() }
                        composable("inbox") { InboxScreen() }
                    }
                }
            }
        }
    }
}

data class BottomTab(val route: String, val label: String, val icon: ImageVector)