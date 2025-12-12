package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.CategoriaDTO
import com.example.zukar.repository.CategoriaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class CategoriaState {
    object Idle : CategoriaState()
    object Loading : CategoriaState()
    data class Success(val categorias: List<CategoriaDTO>) : CategoriaState()
    data class Error(val message: String) : CategoriaState()
}

sealed class CategoriaCreateState {
    object Idle : CategoriaCreateState()
    object Loading : CategoriaCreateState()
    data class Success(val categoria: CategoriaDTO) : CategoriaCreateState()
    data class Error(val message: String) : CategoriaCreateState()
}

class CategoriaViewModel(private val repository: CategoriaRepository) : ViewModel() {
    private val _categoriasState = MutableStateFlow<CategoriaState>(CategoriaState.Idle)
    val categoriasState: StateFlow<CategoriaState> = _categoriasState

    private val _createState = MutableStateFlow<CategoriaCreateState>(CategoriaCreateState.Idle)
    val createState: StateFlow<CategoriaCreateState> = _createState

    fun cargarCategorias() {
        viewModelScope.launch {
            _categoriasState.value = CategoriaState.Loading
            try {
                val response = repository.obtenerCategorias()
                if (response.isSuccessful && response.body() != null) {
                    _categoriasState.value = CategoriaState.Success(response.body()!!)
                } else {
                    _categoriasState.value = CategoriaState.Error("No se pudieron cargar las categorías")
                }
            } catch (e: Exception) {
                _categoriasState.value = CategoriaState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun crearCategoria(categoria: CategoriaDTO) {
        viewModelScope.launch {
            _createState.value = CategoriaCreateState.Loading
            try {
                val response = repository.crearCategoria(categoria)
                if (response.isSuccessful && response.body() != null) {
                    _createState.value = CategoriaCreateState.Success(response.body()!!)
                    cargarCategorias()
                } else {
                    _createState.value = CategoriaCreateState.Error("No se pudo crear la categoría")
                }
            } catch (e: Exception) {
                _createState.value = CategoriaCreateState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun eliminarCategoria(id: Long) {
        viewModelScope.launch {
            try {
                repository.eliminarCategoria(id)
                cargarCategorias()
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }
}

