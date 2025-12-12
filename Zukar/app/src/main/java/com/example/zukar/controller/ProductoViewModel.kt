package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.ProductoDTO
import com.example.zukar.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class ProductoState {
    object Idle : ProductoState()
    object Loading : ProductoState()
    data class Success(val productos: List<ProductoDTO>) : ProductoState()
    data class Error(val message: String) : ProductoState()
}

sealed class ProductoDeleteState {
    object Idle : ProductoDeleteState()
    object Loading : ProductoDeleteState()
    data class Success(val message: String) : ProductoDeleteState()
    data class Error(val message: String) : ProductoDeleteState()
}

sealed class ProductoCreateState {
    object Idle : ProductoCreateState()
    object Loading : ProductoCreateState()
    data class Success(val producto: ProductoDTO) : ProductoCreateState()
    data class Error(val message: String) : ProductoCreateState()
}

sealed class ProductoDetailState {
    object Idle : ProductoDetailState()
    object Loading : ProductoDetailState()
    data class Success(val producto: ProductoDTO) : ProductoDetailState()
    data class Error(val message: String) : ProductoDetailState()
}

class ProductoViewModel(private val repository: ProductoRepository) : ViewModel() {
    private val _productosState = MutableStateFlow<ProductoState>(ProductoState.Idle)
    val productosState: StateFlow<ProductoState> = _productosState

    private val _createState = MutableStateFlow<ProductoCreateState>(ProductoCreateState.Idle)
    val createState: StateFlow<ProductoCreateState> = _createState

    private val _productoState = MutableStateFlow<ProductoDetailState>(ProductoDetailState.Idle)
    val productoState: StateFlow<ProductoDetailState> = _productoState

    private val _deleteState = MutableStateFlow<ProductoDeleteState>(ProductoDeleteState.Idle)
    val deleteState: StateFlow<ProductoDeleteState> = _deleteState

    fun cargarProductos() {
        viewModelScope.launch {
            _productosState.value = ProductoState.Loading
            try {
                val response = repository.obtenerProductos()
                if (response.isSuccessful && response.body() != null) {
                    _productosState.value = ProductoState.Success(response.body()!!)
                } else {
                    _productosState.value = ProductoState.Error("No se pudieron cargar los productos")
                }
            } catch (e: Exception) {
                _productosState.value = ProductoState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun crearProducto(producto: ProductoDTO) {
        viewModelScope.launch {
            _createState.value = ProductoCreateState.Loading
            try {
                android.util.Log.d("ProductoViewModel", "Enviando producto - nombre: ${producto.nombreProducto}, correoVendedor: ${producto.correoVendedor}, precio: ${producto.precio}")
                val response = repository.crearProducto(producto)
                if (response.isSuccessful && response.body() != null) {
                    val productoCreado = response.body()!!
                    android.util.Log.d("ProductoViewModel", "Producto creado exitosamente - ID: ${productoCreado.idProducto}, correoVendedor: ${productoCreado.correoVendedor}")
                    _createState.value = ProductoCreateState.Success(productoCreado)
                    // Recargar productos después de crear uno nuevo
                    cargarProductos()
                } else {
                    android.util.Log.e("ProductoViewModel", "Error al crear producto - código: ${response.code()}, mensaje: ${response.message()}")
                    _createState.value = ProductoCreateState.Error("No se pudo crear el producto: ${response.message()}")
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductoViewModel", "Excepción al crear producto: ${e.message}", e)
                _createState.value = ProductoCreateState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun cargarMisProductos() {
        viewModelScope.launch {
            _productosState.value = ProductoState.Loading
            try {
                val response = repository.obtenerMisProductos()
                if (response.isSuccessful && response.body() != null) {
                    _productosState.value = ProductoState.Success(response.body()!!)
                } else {
                    _productosState.value = ProductoState.Error("No se pudieron cargar tus productos")
                }
            } catch (e: Exception) {
                _productosState.value = ProductoState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun eliminarProducto(id: Long) {
        viewModelScope.launch {
            _deleteState.value = ProductoDeleteState.Loading
            try {
                val response = repository.eliminarProducto(id)
                if (response.isSuccessful) {
                    _deleteState.value = ProductoDeleteState.Success("Producto eliminado exitosamente")
                    // Recargar productos después de eliminar
                    cargarMisProductos()
                } else {
                    val errorMessage = when (response.code()) {
                        403 -> "No tienes permiso para eliminar este producto"
                        404 -> "El producto no fue encontrado"
                        else -> "Error al eliminar el producto: ${response.message()}"
                    }
                    _deleteState.value = ProductoDeleteState.Error(errorMessage)
                }
            } catch (e: Exception) {
                _deleteState.value = ProductoDeleteState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun cargarProducto(id: Long) {
        viewModelScope.launch {
            _productoState.value = ProductoDetailState.Loading
            try {
                val response = repository.obtenerProducto(id)
                if (response.isSuccessful && response.body() != null) {
                    _productoState.value = ProductoDetailState.Success(response.body()!!)
                } else {
                    _productoState.value = ProductoDetailState.Error("No se pudo cargar el producto")
                }
            } catch (e: Exception) {
                _productoState.value = ProductoDetailState.Error("Error de red: ${e.message}")
            }
        }
    }
}

