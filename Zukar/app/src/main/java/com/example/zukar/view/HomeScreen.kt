package com.example.zukar.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import com.example.zukar.navigation.Vistas

private data class BottomBarDestination(
    val label: String,
    val icon: ImageVector,
    val route: String
)

@Composable
fun HomeScreen(navController: NavController) {
    // List of destinations for the bottom bar
    val destinations = listOf(
        BottomBarDestination("Pasteles", Icons.Default.Cookie, Vistas.Pasteles.route),
        BottomBarDestination("Mis Pasteles", Icons.Default.Face, Vistas.MisPasteles.route),
        BottomBarDestination("Mensajes", Icons.Default.MailOutline, Vistas.Mensaje.route),
        BottomBarDestination("Perfil", Icons.Default.Person, Vistas.Perfil.route)
    )

    var selectedRoute by remember { mutableStateOf(Vistas.Pasteles.route) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
            ) {
                destinations.forEach { destination ->
                    NavigationBarItem(
                        selected = selectedRoute == destination.route,
                        onClick = { selectedRoute = destination.route },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (selectedRoute) {
                Vistas.Pasteles.route -> PantallaPasteles(navController)
                Vistas.MisPasteles.route -> PantallaMisPasteles(navController)
                Vistas.Mensaje.route -> PantallaMensajes(navController)
                Vistas.Perfil.route -> PantallaPerfil(navController)
            }
        }
    }
}