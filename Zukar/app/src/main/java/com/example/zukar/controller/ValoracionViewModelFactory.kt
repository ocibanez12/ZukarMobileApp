package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.zukar.repository.ValoracionRepository

class ValoracionViewModelFactory(
    private val repository: ValoracionRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ValoracionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ValoracionViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

