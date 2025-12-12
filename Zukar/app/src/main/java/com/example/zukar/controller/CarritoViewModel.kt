package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.CarritoCompraDTO
import com.example.zukar.repository.CarritoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class CarritoState {
    object Idle : CarritoState()
    object Loading : CarritoState()
    data class Success(val carritos: List<CarritoCompraDTO>) : CarritoState()
    data class Error(val message: String) : CarritoState()
}

sealed class CarritoCreateState {
    object Idle : CarritoCreateState()
    object Loading : CarritoCreateState()
    data class Success(val carrito: CarritoCompraDTO) : CarritoCreateState()
    data class Error(val message: String) : CarritoCreateState()
}

class CarritoViewModel(private val repository: CarritoRepository) : ViewModel() {
    private val _carritosState = MutableStateFlow<CarritoState>(CarritoState.Idle)
    val carritosState: StateFlow<CarritoState> = _carritosState

    private val _createState = MutableStateFlow<CarritoCreateState>(CarritoCreateState.Idle)
    val createState: StateFlow<CarritoCreateState> = _createState

    fun cargarCarritos() {
        viewModelScope.launch {
            _carritosState.value = CarritoState.Loading
            try {
                val response = repository.obtenerCarritos()
                if (response.isSuccessful && response.body() != null) {
                    _carritosState.value = CarritoState.Success(response.body()!!)
                } else {
                    _carritosState.value = CarritoState.Error("No se pudieron cargar los carritos")
                }
            } catch (e: Exception) {
                _carritosState.value = CarritoState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun crearCarrito(carrito: CarritoCompraDTO) {
        viewModelScope.launch {
            _createState.value = CarritoCreateState.Loading
            try {
                val response = repository.crearCarrito(carrito)
                if (response.isSuccessful && response.body() != null) {
                    _createState.value = CarritoCreateState.Success(response.body()!!)
                    cargarCarritos()
                } else {
                    _createState.value = CarritoCreateState.Error("No se pudo crear el carrito")
                }
            } catch (e: Exception) {
                _createState.value = CarritoCreateState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun eliminarCarrito(id: Long) {
        viewModelScope.launch {
            try {
                repository.eliminarCarrito(id)
                cargarCarritos()
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }
}

