package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.UsuarioDTO
import com.example.zukar.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Response

sealed class RegistroState {
    object Idle : RegistroState()
    object Loading : RegistroState()
    data class Success(val usuario: UsuarioDTO) : RegistroState()
    data class Error(val message: String) : RegistroState()
}

class RegistroViewModel(private val repository: UsuarioRepository) : ViewModel() {
    private val _registroState = MutableStateFlow<RegistroState>(RegistroState.Idle)
    val registroState: StateFlow<RegistroState> = _registroState

    fun registrarUsuario(usuarioDTO: UsuarioDTO) {
        viewModelScope.launch {
            _registroState.value = RegistroState.Loading
            try {
                val response: Response<UsuarioDTO> = repository.registrarUsuario(usuarioDTO)
                if (response.isSuccessful && response.body() != null) {
                    _registroState.value = RegistroState.Success(response.body()!!)
                } else {
                    _registroState.value = RegistroState.Error("No se pudo registrar el usuario")
                }
            } catch (e: Exception) {
                _registroState.value = RegistroState.Error("Error de red: ${e.message}")
            }
        }
    }
}
