package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.ComunaDTO
import com.example.zukar.model.ComunaResponse
import com.example.zukar.repository.ComunaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class ComunaState {
    object Idle : ComunaState()
    object Loading : ComunaState()
    data class Success(val comunas: List<ComunaResponse>) : ComunaState()
    data class Error(val message: String) : ComunaState()
}

sealed class ComunaCreateState {
    object Idle : ComunaCreateState()
    object Loading : ComunaCreateState()
    data class Success(val comuna: ComunaResponse) : ComunaCreateState()
    data class Error(val message: String) : ComunaCreateState()
}

class ComunaViewModel(private val repository: ComunaRepository) : ViewModel() {
    private val _comunasState = MutableStateFlow<ComunaState>(ComunaState.Idle)
    val comunasState: StateFlow<ComunaState> = _comunasState

    private val _createState = MutableStateFlow<ComunaCreateState>(ComunaCreateState.Idle)
    val createState: StateFlow<ComunaCreateState> = _createState

    fun cargarComunas() {
        viewModelScope.launch {
            _comunasState.value = ComunaState.Loading
            try {
                val response = repository.obtenerComunas()
                if (response.isSuccessful && response.body() != null) {
                    _comunasState.value = ComunaState.Success(response.body()!!)
                } else {
                    _comunasState.value = ComunaState.Error("No se pudieron cargar las comunas")
                }
            } catch (e: Exception) {
                _comunasState.value = ComunaState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun crearComuna(comuna: ComunaDTO) {
        viewModelScope.launch {
            _createState.value = ComunaCreateState.Loading
            try {
                val response = repository.crearComuna(comuna)
                if (response.isSuccessful && response.body() != null) {
                    _createState.value = ComunaCreateState.Success(response.body()!!)
                    cargarComunas()
                } else {
                    _createState.value = ComunaCreateState.Error("No se pudo crear la comuna")
                }
            } catch (e: Exception) {
                _createState.value = ComunaCreateState.Error("Error de red: ${e.message}")
            }
        }
    }
}

