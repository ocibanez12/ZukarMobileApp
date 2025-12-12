package com.example.zukar.navigation

sealed class Vistas(val route: String) {
    object Login : Vistas("login")
    object Registro : Vistas("registro")

    // Routes for bottom navigation
    object Pasteles : Vistas("pasteles")
    object MisPasteles : Vistas("misPasteles")
    object Mensaje : Vistas("mensaje")
    object Perfil : Vistas("perfil")
    object AgregarPastel : Vistas("agregarPastel")
    object Producto : Vistas("producto/{productoId}") {
        fun createRoute(productoId: Long) = "producto/$productoId"
    }
    object Carrito : Vistas("carrito")
    object Conversacion : Vistas("conversacion/{otroUsuarioCorreo}/{otroUsuarioNombre}") {
        fun createRoute(otroUsuarioCorreo: String, otroUsuarioNombre: String? = null) = 
            "conversacion/${otroUsuarioCorreo}/${otroUsuarioNombre ?: otroUsuarioCorreo}"
    }
    object QrScanner : Vistas("qr-scanner")
}