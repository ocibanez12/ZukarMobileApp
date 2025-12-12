package com.example.zukar.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.zukar.controller.LoginViewModel
import com.example.zukar.controller.LoginViewModelFactory
import com.example.zukar.db.ZukarDB
import com.example.zukar.repository.UsuarioRepository
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.zukar.view.BarraInferiorZukar
import com.example.zukar.view.PantallaLogin
import com.example.zukar.view.RegistroUsuario
import com.example.zukar.view.VistaAgregarPastel
import com.example.zukar.view.QrScannerScreen
import com.example.zukar.view.VistaCarrito
import com.example.zukar.view.VistaConversacion
import com.example.zukar.view.VistaProducto

@Composable
fun AppNavigation(
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit
) {
    val context = LocalContext.current
    val navController = rememberNavController()
    val lifecycleOwner = LocalLifecycleOwner.current

    // Initialize database and repositories once
    val database = remember { ZukarDB.get(context) }
    val usuarioRepository = remember { UsuarioRepository(database) }
    
    // ViewModel compartido del carrito a nivel de Activity
    val carritoViewModel: com.example.zukar.controller.CarritoLocalViewModel = viewModel(
        viewModelStoreOwner = lifecycleOwner as androidx.lifecycle.ViewModelStoreOwner
    )

    NavHost(
        navController = navController,
        startDestination = Vistas.Login.route
    ) {
        composable(Vistas.Login.route) {
            val loginViewModel: LoginViewModel = viewModel(
                factory = LoginViewModelFactory(usuarioRepository)
            )

            PantallaLogin(
                viewModel = loginViewModel,
                isDarkMode = isDarkMode,
                onToggleTheme = onToggleTheme,
                onLoginSuccess = {
                    navController.navigate(Vistas.Pasteles.route) {
                        popUpTo(Vistas.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Vistas.Registro.route)
                }
            )
        }

        composable(Vistas.Registro.route) {
            RegistroUsuario(navController = navController, repository = usuarioRepository)
        }

        composable(Vistas.Pasteles.route) {
            BarraInferiorZukar(globalNavController  = navController)
        }

        composable(Vistas.AgregarPastel.route) {
            VistaAgregarPastel(navController = navController)
        }

        composable(
            route = "producto/{productoId}",
            arguments = listOf(navArgument("productoId") { type = NavType.LongType })
        ) { backStackEntry ->
            val productoId = backStackEntry.arguments?.getLong("productoId") ?: 0L
            VistaProducto(
                navController = navController,
                productoId = productoId,
                carritoViewModel = carritoViewModel
            )
        }

        composable(Vistas.Carrito.route) {
            VistaCarrito(
                navController = navController,
                carritoViewModel = carritoViewModel
            )
        }

        composable(
            route = "conversacion/{otroUsuarioCorreo}/{otroUsuarioNombre}",
            arguments = listOf(
                navArgument("otroUsuarioCorreo") { type = NavType.StringType },
                navArgument("otroUsuarioNombre") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val otroUsuarioCorreo = backStackEntry.arguments?.getString("otroUsuarioCorreo") ?: ""
            val otroUsuarioNombre = backStackEntry.arguments?.getString("otroUsuarioNombre")
            VistaConversacion(
                navController = navController,
                otroUsuarioCorreo = otroUsuarioCorreo,
                otroUsuarioNombre = otroUsuarioNombre
            )
        }

        composable(Vistas.QrScanner.route) {
            QrScannerScreen(
                onQrScanned = { qrValue ->
                    // Parsear el QR y navegar al producto
                    val productoId = parseProductIdFromQr(qrValue)
                    if (productoId != null) {
                        navController.navigate("producto/$productoId") {
                            popUpTo(Vistas.QrScanner.route) { inclusive = true }
                        }
                    } else {
                        android.util.Log.e("AppNavigation", "QR no válido: $qrValue")
                        navController.popBackStack()
                    }
                },
                onClose = {
                    navController.popBackStack()
                }
            )
        }
    }
}

/**
 * Parsea el ID del producto desde el valor del QR.
 * Soporta diferentes formatos:
 * - Solo número: "123"
 * - URL: "zukar://producto/123" o "http://zukar.com/producto/123"
 * - Ruta: "producto/123"
 */
private fun parseProductIdFromQr(qrValue: String): Long? {
    return try {
        // Intentar parsear directamente como número
        qrValue.trim().toLongOrNull() ?: run {
            // Buscar patrones de URL o ruta
            val patterns = listOf(
                Regex("producto/(\\d+)", RegexOption.IGNORE_CASE),
                Regex("product/(\\d+)", RegexOption.IGNORE_CASE),
                Regex(".*/producto/(\\d+)", RegexOption.IGNORE_CASE),
                Regex(".*/product/(\\d+)", RegexOption.IGNORE_CASE),
                Regex("id[=:](\\d+)", RegexOption.IGNORE_CASE)
            )
            
            patterns.firstNotNullOfOrNull { pattern ->
                pattern.find(qrValue)?.groupValues?.get(1)?.toLongOrNull()
            }
        }
    } catch (e: Exception) {
        android.util.Log.e("AppNavigation", "Error al parsear QR: ${e.message}")
        null
    }
}