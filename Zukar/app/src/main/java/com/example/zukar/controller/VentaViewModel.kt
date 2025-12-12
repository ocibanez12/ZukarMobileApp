package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.VentaDTO
import com.example.zukar.model.VentaResponse
import com.example.zukar.repository.VentaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class VentaState {
    object Idle : VentaState()
    object Loading : VentaState()
    data class Success(val ventas: List<VentaResponse>) : VentaState()
    data class Error(val message: String) : VentaState()
}

sealed class VentaCreateState {
    object Idle : VentaCreateState()
    object Loading : VentaCreateState()
    data class Success(val venta: VentaResponse) : VentaCreateState()
    data class Error(val message: String) : VentaCreateState()
}

class VentaViewModel(private val repository: VentaRepository) : ViewModel() {
    private val _ventasState = MutableStateFlow<VentaState>(VentaState.Idle)
    val ventasState: StateFlow<VentaState> = _ventasState

    private val _createState = MutableStateFlow<VentaCreateState>(VentaCreateState.Idle)
    val createState: StateFlow<VentaCreateState> = _createState

    fun cargarVentas() {
        viewModelScope.launch {
            _ventasState.value = VentaState.Loading
            try {
                val response = repository.obtenerVentas()
                if (response.isSuccessful && response.body() != null) {
                    _ventasState.value = VentaState.Success(response.body()!!)
                } else {
                    _ventasState.value = VentaState.Error("No se pudieron cargar las ventas")
                }
            } catch (e: Exception) {
                _ventasState.value = VentaState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun crearVenta(venta: VentaDTO) {
        viewModelScope.launch {
            _createState.value = VentaCreateState.Loading
            try {
                val response = repository.crearVenta(venta)
                if (response.isSuccessful && response.body() != null) {
                    _createState.value = VentaCreateState.Success(response.body()!!)
                    cargarVentas()
                } else {
                    _createState.value = VentaCreateState.Error("No se pudo crear la venta")
                }
            } catch (e: Exception) {
                _createState.value = VentaCreateState.Error("Error de red: ${e.message}")
            }
        }
    }
}

