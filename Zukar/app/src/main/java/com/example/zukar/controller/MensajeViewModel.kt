package com.example.zukar.controller

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zukar.model.ConversacionDTO
import com.example.zukar.model.MensajeDTO
import com.example.zukar.model.MensajeResponse
import com.example.zukar.repository.MensajeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class MensajeState {
    object Idle : MensajeState()
    object Loading : MensajeState()
    data class Success(val mensajes: List<MensajeResponse>) : MensajeState()
    data class Error(val message: String) : MensajeState()
}

sealed class ConversacionState {
    object Idle : ConversacionState()
    object Loading : ConversacionState()
    data class Success(val conversaciones: List<ConversacionDTO>) : ConversacionState()
    data class Error(val message: String) : ConversacionState()
}

sealed class ConversacionMensajesState {
    object Idle : ConversacionMensajesState()
    object Loading : ConversacionMensajesState()
    data class Success(val mensajes: List<MensajeResponse>) : ConversacionMensajesState()
    data class Error(val message: String) : ConversacionMensajesState()
}

sealed class MensajeCreateState {
    object Idle : MensajeCreateState()
    object Loading : MensajeCreateState()
    data class Success(val mensaje: MensajeResponse) : MensajeCreateState()
    data class Error(val message: String) : MensajeCreateState()
}

class MensajeViewModel(private val repository: MensajeRepository) : ViewModel() {
    private val _mensajesState = MutableStateFlow<MensajeState>(MensajeState.Idle)
    val mensajesState: StateFlow<MensajeState> = _mensajesState

    private val _conversacionesState = MutableStateFlow<ConversacionState>(ConversacionState.Idle)
    val conversacionesState: StateFlow<ConversacionState> = _conversacionesState

    private val _conversacionMensajesState = MutableStateFlow<ConversacionMensajesState>(ConversacionMensajesState.Idle)
    val conversacionMensajesState: StateFlow<ConversacionMensajesState> = _conversacionMensajesState

    private val _createState = MutableStateFlow<MensajeCreateState>(MensajeCreateState.Idle)
    val createState: StateFlow<MensajeCreateState> = _createState

    fun cargarMensajes() {
        viewModelScope.launch {
            _mensajesState.value = MensajeState.Loading
            try {
                val response = repository.obtenerMensajes()
                if (response.isSuccessful && response.body() != null) {
                    _mensajesState.value = MensajeState.Success(response.body()!!)
                } else {
                    _mensajesState.value = MensajeState.Error("No se pudieron cargar los mensajes")
                }
            } catch (e: Exception) {
                _mensajesState.value = MensajeState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun cargarConversaciones() {
        viewModelScope.launch {
            _conversacionesState.value = ConversacionState.Loading
            try {
                android.util.Log.d("MensajeViewModel", "Cargando conversaciones...")
                val response = repository.obtenerConversaciones()
                android.util.Log.d("MensajeViewModel", "Respuesta conversaciones - código: ${response.code()}, exitosa: ${response.isSuccessful}")
                if (response.isSuccessful && response.body() != null) {
                    val conversaciones = response.body()!!
                    android.util.Log.d("MensajeViewModel", "Conversaciones cargadas: ${conversaciones.size}")
                    _conversacionesState.value = ConversacionState.Success(conversaciones)
                } else {
                    val errorMsg = "No se pudieron cargar las conversaciones (${response.code()}: ${response.message()})"
                    android.util.Log.e("MensajeViewModel", errorMsg)
                    if (response.errorBody() != null) {
                        android.util.Log.e("MensajeViewModel", "Error body: ${response.errorBody()?.string()}")
                    }
                    _conversacionesState.value = ConversacionState.Error(errorMsg)
                }
            } catch (e: Exception) {
                android.util.Log.e("MensajeViewModel", "Excepción al cargar conversaciones: ${e.message}", e)
                _conversacionesState.value = ConversacionState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun cargarMensajesConversacion(otroUsuarioCorreo: String) {
        viewModelScope.launch {
            _conversacionMensajesState.value = ConversacionMensajesState.Loading
            try {
                android.util.Log.d("MensajeViewModel", "Cargando mensajes de conversación con: $otroUsuarioCorreo")
                val response = repository.obtenerMensajesConversacion(otroUsuarioCorreo)
                android.util.Log.d("MensajeViewModel", "Respuesta mensajes - código: ${response.code()}, exitosa: ${response.isSuccessful}")
                if (response.isSuccessful && response.body() != null) {
                    val mensajes = response.body()!!
                    android.util.Log.d("MensajeViewModel", "Mensajes cargados: ${mensajes.size}")
                    _conversacionMensajesState.value = ConversacionMensajesState.Success(mensajes)
                } else {
                    val errorMsg = "No se pudieron cargar los mensajes (${response.code()}: ${response.message()})"
                    android.util.Log.e("MensajeViewModel", errorMsg)
                    if (response.errorBody() != null) {
                        android.util.Log.e("MensajeViewModel", "Error body: ${response.errorBody()?.string()}")
                    }
                    _conversacionMensajesState.value = ConversacionMensajesState.Error(errorMsg)
                }
            } catch (e: Exception) {
                android.util.Log.e("MensajeViewModel", "Excepción al cargar mensajes: ${e.message}", e)
                _conversacionMensajesState.value = ConversacionMensajesState.Error("Error de red: ${e.message}")
            }
        }
    }

    fun crearMensaje(mensaje: MensajeDTO) {
        viewModelScope.launch {
            _createState.value = MensajeCreateState.Loading
            try {
                android.util.Log.d("MensajeViewModel", "Creando mensaje - remitente: ${mensaje.remitente}, destinatario: ${mensaje.destinatario}, contenido: ${mensaje.contenido}")
                val response = repository.crearMensaje(mensaje)
                android.util.Log.d("MensajeViewModel", "Respuesta crear mensaje - código: ${response.code()}, exitosa: ${response.isSuccessful}")
                if (response.isSuccessful && response.body() != null) {
                    android.util.Log.d("MensajeViewModel", "Mensaje creado exitosamente")
                    _createState.value = MensajeCreateState.Success(response.body()!!)
                    // Recargar mensajes de la conversación después de crear uno nuevo
                    cargarMensajesConversacion(mensaje.destinatario)
                    // Recargar conversaciones
                    cargarConversaciones()
                } else {
                    val errorMsg = "No se pudo crear el mensaje (${response.code()}: ${response.message()})"
                    android.util.Log.e("MensajeViewModel", errorMsg)
                    if (response.errorBody() != null) {
                        android.util.Log.e("MensajeViewModel", "Error body: ${response.errorBody()?.string()}")
                    }
                    _createState.value = MensajeCreateState.Error(errorMsg)
                }
            } catch (e: Exception) {
                android.util.Log.e("MensajeViewModel", "Excepción al crear mensaje: ${e.message}", e)
                _createState.value = MensajeCreateState.Error("Error de red: ${e.message}")
            }
        }
    }
}

