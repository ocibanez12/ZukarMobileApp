package com.example.zukar.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.zukar.controller.ConversacionMensajesState
import com.example.zukar.controller.MensajeCreateState
import com.example.zukar.controller.MensajeViewModel
import com.example.zukar.controller.MensajeViewModelFactory
import com.example.zukar.db.ZukarDB
import com.example.zukar.model.MensajeDTO
import com.example.zukar.model.MensajeResponse
import com.example.zukar.repository.MensajeRepository
import com.example.zukar.ui.theme.ZukarLavender
import com.example.zukar.ui.theme.ZukarMint
import com.example.zukar.ui.theme.ZukarPeach

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VistaConversacion(
    navController: NavController,
    otroUsuarioCorreo: String,
    otroUsuarioNombre: String? = null
) {
    val context = LocalContext.current
    val db = ZukarDB.get(context)
    val usuarioDao = db.usuarioDAO()
    val usuarioActual = remember { mutableStateOf<String?>(null) }
    
    // Obtener usuario actual
    LaunchedEffect(Unit) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val usuarios = usuarioDao.findAll()
            usuarioActual.value = usuarios.firstOrNull()?.correo
            android.util.Log.d("VistaConversacion", "Usuario actual obtenido: ${usuarioActual.value}")
            if (usuarioActual.value == null) {
                android.util.Log.w("VistaConversacion", "ADVERTENCIA: No se encontró usuario actual en la BD")
            }
        }
    }

    val repository = MensajeRepository()
    val viewModel: MensajeViewModel = viewModel(
        factory = MensajeViewModelFactory(repository)
    )

    val mensajesState by viewModel.conversacionMensajesState.collectAsState()
    val createState by viewModel.createState.collectAsState()
    var mensajeTexto by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(otroUsuarioCorreo) {
        viewModel.cargarMensajesConversacion(otroUsuarioCorreo)
    }

    // Scroll al final cuando se agregan nuevos mensajes
    LaunchedEffect(mensajesState) {
        if (mensajesState is ConversacionMensajesState.Success) {
            val mensajes = (mensajesState as ConversacionMensajesState.Success).mensajes
            if (mensajes.isNotEmpty()) {
                listState.animateScrollToItem(mensajes.size - 1)
            }
        }
    }

    // Limpiar mensaje después de enviar y recargar mensajes
    LaunchedEffect(createState) {
        when (val state = createState) {
            is MensajeCreateState.Success -> {
                mensajeTexto = ""
                Toast.makeText(context, "Mensaje enviado", Toast.LENGTH_SHORT).show()
                // Recargar mensajes de la conversación
                viewModel.cargarMensajesConversacion(otroUsuarioCorreo)
            }
            is MensajeCreateState.Error -> {
                Toast.makeText(context, "Error: ${state.message}", Toast.LENGTH_LONG).show()
                android.util.Log.e("VistaConversacion", "Error al crear mensaje: ${state.message}")
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = otroUsuarioNombre ?: otroUsuarioCorreo,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Conversación",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Lista de mensajes
            when (val state = mensajesState) {
                is ConversacionMensajesState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                is ConversacionMensajesState.Success -> {
                    if (state.mensajes.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .weight(1f)
                                .background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(
                                            ZukarPeach.copy(alpha = 0.3f),
                                            ZukarLavender.copy(alpha = 0.2f)
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "No hay mensajes aún",
                                    fontSize = 16.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                                Text(
                                    text = "Envía el primer mensaje",
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .weight(1f)
                                .background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(
                                            ZukarMint.copy(alpha = 0.2f),
                                            ZukarLavender.copy(alpha = 0.1f)
                                        )
                                    )
                                ),
                            state = listState,
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(state.mensajes) { mensaje ->
                                MensajeBurbuja(
                                    mensaje = mensaje,
                                    esMio = mensaje.remitente == usuarioActual.value
                                )
                            }
                        }
                    }
                }
                is ConversacionMensajesState.Error -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Error: ${state.message}",
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                else -> {}
            }

            // Campo de entrada de mensaje
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = mensajeTexto,
                        onValueChange = { mensajeTexto = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Escribe un mensaje...") },
                        enabled = createState !is MensajeCreateState.Loading && usuarioActual.value != null,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedBorderColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(20.dp),
                        maxLines = 4
                    )

                    IconButton(
                        onClick = {
                            if (mensajeTexto.isNotBlank() && usuarioActual.value != null) {
                                val mensaje = MensajeDTO(
                                    remitente = usuarioActual.value!!,
                                    destinatario = otroUsuarioCorreo,
                                    contenido = mensajeTexto.trim()
                                )
                                viewModel.crearMensaje(mensaje)
                            }
                        },
                        enabled = mensajeTexto.isNotBlank() && 
                                createState !is MensajeCreateState.Loading && 
                                usuarioActual.value != null
                    ) {
                        if (createState is MensajeCreateState.Loading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.primary
                            )
                        } else {
                            Icon(
                                Icons.Default.Send,
                                contentDescription = "Enviar",
                                tint = if (mensajeTexto.isNotBlank()) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MensajeBurbuja(
    mensaje: MensajeResponse,
    esMio: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (esMio) Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .padding(horizontal = 4.dp),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (esMio) 16.dp else 4.dp,
                bottomEnd = if (esMio) 4.dp else 16.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = if (esMio) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                }
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (!esMio) {
                    Text(
                        text = mensaje.remitente,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
                Text(
                    text = mensaje.contenido,
                    fontSize = 14.sp,
                    color = if (esMio) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
                if (!mensaje.fechaEnvio.isNullOrBlank()) {
                    Text(
                        text = mensaje.fechaEnvio.take(16).replace("T", " "),
                        fontSize = 10.sp,
                        color = if (esMio) {
                            MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        },
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        }
    }
}

