package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.ProductoDTO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CarritoItem(
    val producto: ProductoDTO,
    var cantidad: Int = 1
)

class CarritoLocalViewModel : ViewModel() {
    private val _carritoItems = MutableStateFlow<List<CarritoItem>>(emptyList())
    val carritoItems: StateFlow<List<CarritoItem>> = _carritoItems.asStateFlow()

    val total: Double
        get() = _carritoItems.value.sumOf { (it.producto.precio ?: 0.0) * it.cantidad }

    fun agregarProducto(producto: ProductoDTO) {
        val items = _carritoItems.value.toMutableList()
        val itemExistente = items.find { it.producto.idProducto == producto.idProducto }
        
        if (itemExistente != null) {
            val index = items.indexOf(itemExistente)
            items[index] = itemExistente.copy(cantidad = itemExistente.cantidad + 1)
            android.util.Log.d("CarritoViewModel", "Producto existente actualizado: ${producto.nombreProducto}, cantidad: ${items[index].cantidad}")
        } else {
            items.add(CarritoItem(producto = producto, cantidad = 1))
            android.util.Log.d("CarritoViewModel", "Producto agregado: ${producto.nombreProducto}, total items: ${items.size}")
        }
        
        _carritoItems.value = items
        android.util.Log.d("CarritoViewModel", "Total productos en carrito: ${_carritoItems.value.size}")
    }

    fun actualizarCantidad(productoId: Long?, nuevaCantidad: Int) {
        if (nuevaCantidad <= 0) {
            eliminarProducto(productoId)
            return
        }
        
        val items = _carritoItems.value.map {
            if (it.producto.idProducto == productoId) {
                it.copy(cantidad = nuevaCantidad)
            } else {
                it
            }
        }
        _carritoItems.value = items
    }

    fun eliminarProducto(productoId: Long?) {
        _carritoItems.value = _carritoItems.value.filter {
            it.producto.idProducto != productoId
        }
    }

    fun limpiarCarrito() {
        _carritoItems.value = emptyList()
    }
}

