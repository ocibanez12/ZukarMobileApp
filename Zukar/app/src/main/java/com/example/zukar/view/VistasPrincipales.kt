package com.example.zukar.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.zukar.navigation.Vistas

data class BottomDestination(
    val label: String,
    val route: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraInferiorZukar(globalNavController: NavHostController) {
    val navController = rememberNavController() // NavHost interno
    val lifecycleOwner = LocalLifecycleOwner.current
    val carritoViewModel: com.example.zukar.controller.CarritoLocalViewModel = viewModel(
        viewModelStoreOwner = lifecycleOwner as androidx.lifecycle.ViewModelStoreOwner
    )
    val destinations = listOf(
        BottomDestination("Pasteles", Vistas.Pasteles.route, Icons.Default.Cookie),
        BottomDestination("Mis Pasteles", Vistas.MisPasteles.route, Icons.Default.Face),
        BottomDestination("Carrito", Vistas.Carrito.route, Icons.Default.ShoppingCart),
        BottomDestination("Mensajes", Vistas.Mensaje.route, Icons.Default.MailOutline),
        BottomDestination("Perfil", Vistas.Perfil.route, Icons.Default.Person),
    )

    var selectedRoute by remember { mutableStateOf(Vistas.Pasteles.route) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                destinations.forEach { destination ->
                    NavigationBarItem(
                        selected = selectedRoute == destination.route,
                        onClick = {
                            selectedRoute = destination.route
                            navController.navigate(destination.route) {
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) }
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { globalNavController.navigate(Vistas.AgregarPastel.route) }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Pastel")
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Vistas.Pasteles.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Vistas.Pasteles.route) { PantallaPasteles(globalNavController) }
            composable(Vistas.MisPasteles.route) { PantallaMisPasteles(globalNavController) }
            composable(Vistas.Carrito.route) { 
                VistaCarrito(
                    navController = navController,
                    carritoViewModel = carritoViewModel
                ) 
            }
            composable(Vistas.Mensaje.route) { PantallaMensajes(globalNavController) }
            composable(Vistas.Perfil.route) { PantallaPerfil(globalNavController) }
        }
    }
}

