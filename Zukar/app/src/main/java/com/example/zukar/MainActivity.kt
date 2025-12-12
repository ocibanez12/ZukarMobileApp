package com.example.zukar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.zukar.navigation.AppNavigation
import com.example.zukar.ui.theme.ZukarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inicializar RetrofitProvider con el contexto para el interceptor de autenticación
        com.example.zukar.network.RetrofitProvider.initialize(this)
        
        enableEdgeToEdge()
        setContent {
            val systemIsDark = isSystemInDarkTheme()
            var isDarkMode by remember(systemIsDark) { mutableStateOf(systemIsDark) }

            ZukarTheme(darkTheme = isDarkMode) {
                AppNavigation(
                    isDarkMode = isDarkMode,
                    onToggleTheme = { isDarkMode = !isDarkMode }
                )
            }
        }
    }
}