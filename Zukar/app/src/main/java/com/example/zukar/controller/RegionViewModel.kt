package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.RegionDTO
import com.example.zukar.repository.RegionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class RegionCreateState {
    object Idle : RegionCreateState()
    object Loading : RegionCreateState()
    data class Success(val region: RegionDTO) : RegionCreateState()
    data class Error(val message: String) : RegionCreateState()
}

class RegionViewModel(private val repository: RegionRepository) : ViewModel() {
    private val _createState = MutableStateFlow<RegionCreateState>(RegionCreateState.Idle)
    val createState: StateFlow<RegionCreateState> = _createState

    fun crearRegion(region: RegionDTO) {
        viewModelScope.launch {
            _createState.value = RegionCreateState.Loading
            try {
                val response = repository.crearRegion(region)
                if (response.isSuccessful && response.body() != null) {
                    _createState.value = RegionCreateState.Success(response.body()!!)
                } else {
                    _createState.value = RegionCreateState.Error("No se pudo crear la región")
                }
            } catch (e: Exception) {
                _createState.value = RegionCreateState.Error("Error de red: ${e.message}")
            }
        }
    }
}

