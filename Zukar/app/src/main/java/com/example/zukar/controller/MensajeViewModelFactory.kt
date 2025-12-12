package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.zukar.repository.MensajeRepository

class MensajeViewModelFactory(
    private val repository: MensajeRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MensajeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MensajeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

