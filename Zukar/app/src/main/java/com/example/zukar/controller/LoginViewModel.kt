package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.LoginDTO
import com.example.zukar.model.UsuarioDTO
import com.example.zukar.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Response

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val usuario: UsuarioDTO) : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(private val repository: UsuarioRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    fun onLogin(correo: String, pass: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val loginDTO = LoginDTO(correo, pass)
                val response = repository.validarCredenciales(loginDTO)

                if (response.isSuccessful && response.body() != null) {
                    val loginResponse = response.body()!!
                    _loginState.value = LoginState.Success(loginResponse.usuario)
                } else {
                    _loginState.value = LoginState.Error("Correo o contraseña incorrectos")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error("Error de red: ${e.message}")
            }
        }
    }
}
