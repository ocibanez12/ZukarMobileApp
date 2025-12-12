package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.CompraDTO
import com.example.zukar.repository.CompraRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class CompraState {
    object Idle : CompraState()
    object Loading : CompraState()
    data class Success(val compras: List<CompraDTO>) : CompraState()
    data class Error(val message: String) : CompraState()
}

sealed class CompraCreateState {
    object Idle : CompraCreateState()
    object Loading : CompraCreateState()
    data class Success(val compra: CompraDTO) : CompraCreateState()
    data class Error(val message: String) : CompraCreateState()
}

class CompraViewModel(private val repository: CompraRepository) : ViewModel() {
    private val _comprasState = MutableStateFlow<CompraState>(CompraState.Idle)
    val comprasState: StateFlow<CompraState> = _comprasState

    private val _createState = MutableStateFlow<CompraCreateState>(CompraCreateState.Idle)
    val createState: StateFlow<CompraCreateState> = _createState

    fun cargarCompras() {
        viewModelScope.launch {
            _comprasState.value = CompraState.Loading
            try {
                val response = repository.obtenerCompras()
                if (response.isSuccessful && response.body() != null) {
                    _comprasState.value = CompraState.Success(response.body()!!)
                } else {
                    _comprasState.value = CompraState.Error("No se pudieron cargar las compras")
                }
            } catch (e: Exception) {
                _comprasState.value = CompraState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun crearCompra(compra: CompraDTO) {
        viewModelScope.launch {
            _createState.value = CompraCreateState.Loading
            try {
                val response = repository.crearCompra(compra)
                if (response.isSuccessful && response.body() != null) {
                    _createState.value = CompraCreateState.Success(response.body()!!)
                    cargarCompras()
                } else {
                    _createState.value = CompraCreateState.Error("No se pudo crear la compra")
                }
            } catch (e: Exception) {
                _createState.value = CompraCreateState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun eliminarCompra(id: Long) {
        viewModelScope.launch {
            try {
                repository.eliminarCompra(id)
                cargarCompras()
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }
}

