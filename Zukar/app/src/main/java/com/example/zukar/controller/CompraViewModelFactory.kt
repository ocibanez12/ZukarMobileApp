package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.zukar.repository.CompraRepository

class CompraViewModelFactory(
    private val repository: CompraRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CompraViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CompraViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

