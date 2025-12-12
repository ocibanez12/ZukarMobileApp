package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.db.ZukarDB
import com.example.zukar.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PerfilState {
    object Loading : PerfilState()
    data class Success(val usuario: Usuario?) : PerfilState()
    data class Error(val message: String) : PerfilState()
}

class PerfilViewModel(private val db: ZukarDB) : ViewModel() {
    private val _perfilState = MutableStateFlow<PerfilState>(PerfilState.Loading)
    val perfilState: StateFlow<PerfilState> = _perfilState

    fun cargarPerfil() {
        viewModelScope.launch {
            _perfilState.value = PerfilState.Loading
            try {
                // Obtener el primer usuario de la base de datos (usuario logueado)
                val usuarios = db.usuarioDAO().findAll()
                if (usuarios.isNotEmpty()) {
                    _perfilState.value = PerfilState.Success(usuarios.first())
                } else {
                    _perfilState.value = PerfilState.Success(null)
                }
            } catch (e: Exception) {
                _perfilState.value = PerfilState.Error("Error al cargar perfil: ${e.message}")
            }
        }
    }

    fun cerrarSesion() {
        viewModelScope.launch {
            try {
                val usuarios = db.usuarioDAO().findAll()
                usuarios.forEach { usuario ->
                    db.usuarioDAO().delete(usuario)
                }
            } catch (e: Exception) {
                // Manejar error silenciosamente
            }
        }
    }
}

