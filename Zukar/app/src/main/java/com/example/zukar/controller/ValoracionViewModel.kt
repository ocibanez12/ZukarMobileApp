package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.ValoracionDTO
import com.example.zukar.model.ValoracionResponse
import com.example.zukar.repository.ValoracionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class ValoracionState {
    object Idle : ValoracionState()
    object Loading : ValoracionState()
    data class Success(val valoraciones: List<ValoracionResponse>) : ValoracionState()
    data class Error(val message: String) : ValoracionState()
}

sealed class ValoracionCreateState {
    object Idle : ValoracionCreateState()
    object Loading : ValoracionCreateState()
    data class Success(val valoracion: ValoracionResponse) : ValoracionCreateState()
    data class Error(val message: String) : ValoracionCreateState()
}

class ValoracionViewModel(private val repository: ValoracionRepository) : ViewModel() {
    private val _valoracionesState = MutableStateFlow<ValoracionState>(ValoracionState.Idle)
    val valoracionesState: StateFlow<ValoracionState> = _valoracionesState

    private val _createState = MutableStateFlow<ValoracionCreateState>(ValoracionCreateState.Idle)
    val createState: StateFlow<ValoracionCreateState> = _createState

    fun cargarValoraciones() {
        viewModelScope.launch {
            _valoracionesState.value = ValoracionState.Loading
            try {
                val response = repository.obtenerValoraciones()
                if (response.isSuccessful && response.body() != null) {
                    _valoracionesState.value = ValoracionState.Success(response.body()!!)
                } else {
                    _valoracionesState.value = ValoracionState.Error("No se pudieron cargar las valoraciones")
                }
            } catch (e: Exception) {
                _valoracionesState.value = ValoracionState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun crearValoracion(valoracion: ValoracionDTO) {
        viewModelScope.launch {
            _createState.value = ValoracionCreateState.Loading
            try {
                val response = repository.crearValoracion(valoracion)
                if (response.isSuccessful && response.body() != null) {
                    _createState.value = ValoracionCreateState.Success(response.body()!!)
                    cargarValoraciones()
                } else {
                    _createState.value = ValoracionCreateState.Error("No se pudo crear la valoración")
                }
            } catch (e: Exception) {
                _createState.value = ValoracionCreateState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun eliminarValoracion(id: Long) {
        viewModelScope.launch {
            try {
                repository.eliminarValoracion(id)
                cargarValoraciones()
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }
}

