package com.example.zukar.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.zukar.db.ZukarDB
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.zukar.controller.ProductoCreateState
import com.example.zukar.controller.ProductoViewModel
import com.example.zukar.controller.ProductoViewModelFactory
import com.example.zukar.model.ProductoDTO
import com.example.zukar.repository.ProductoRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VistaAgregarPastel(navController: NavController) {
    val context = LocalContext.current
    val repository = ProductoRepository()
    val viewModel: ProductoViewModel = viewModel(
        factory = ProductoViewModelFactory(repository)
    )

    var nombrePastel by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var imagen by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var tipoExpanded by remember { mutableStateOf(false) }
    
    // Opciones de tipos de productos
    val tiposProducto = listOf(
        "Torta",
        "Pastel",
        "Cupcake",
        "Galletas",
        "Brownie",
        "Cheesecake",
        "Pie",
        "Donas",
        "Macarons",
        "Otro"
    )
    
    // Obtener correo del usuario actual
    val db = ZukarDB.get(context)
    val usuarioDao = db.usuarioDAO()
    var usuarioActual by remember { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            try {
                val usuarios = usuarioDao.findAll()
                android.util.Log.d("VistaAgregarPastel", "Usuarios encontrados en BD: ${usuarios.size}")
                usuarios.forEach { u ->
                    android.util.Log.d("VistaAgregarPastel", "Usuario - ID: ${u.id}, correo: ${u.correo}, contrasena: ${u.contrasena.take(3)}...")
                }
                usuarioActual = usuarios.firstOrNull()?.correo
                android.util.Log.d("VistaAgregarPastel", "Correo del usuario actual: $usuarioActual")
                if (usuarioActual.isNullOrBlank()) {
                    android.util.Log.w("VistaAgregarPastel", "ADVERTENCIA: No se encontró usuario en la base de datos local. ¿Has iniciado sesión?")
                }
            } catch (e: Exception) {
                android.util.Log.e("VistaAgregarPastel", "Error al obtener usuario: ${e.message}", e)
            }
        }
    }

    val createState by viewModel.createState.collectAsState()

    LaunchedEffect(createState) {
        when (val state = createState) {
            is ProductoCreateState.Success -> {
                Toast.makeText(context, "¡Pastel publicado exitosamente! 🎂", Toast.LENGTH_SHORT).show()
                navController.popBackStack()
            }
            is ProductoCreateState.Error -> {
                Toast.makeText(context, "Error: ${state.message}", Toast.LENGTH_LONG).show()
            }
            else -> { /* Idle o Loading */ }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Publicar Pastel",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Comparte tu deliciosa creación",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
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
                .verticalScroll(rememberScrollState())
        ) {
            // Card decorativo
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            Icons.Default.Cookie,
                            contentDescription = null,
                            modifier = Modifier
                                .height(48.dp)
                                .padding(bottom = 8.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Nuevo Pastel",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Formulario
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = nombrePastel,
                    onValueChange = { nombrePastel = it },
                    label = { Text("Nombre del Pastel *") },
                    placeholder = { Text("Ej: Torta de Chocolate") },
                    leadingIcon = {
                        Icon(Icons.Default.Cookie, contentDescription = null)
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = createState !is ProductoCreateState.Loading,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        focusedBorderColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(16.dp)
                )

                OutlinedTextField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    label = { Text("Descripción") },
                    placeholder = { Text("Describe tu pastel...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    enabled = createState !is ProductoCreateState.Loading,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        focusedBorderColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(16.dp)
                )

                OutlinedTextField(
                    value = precio,
                    onValueChange = { precio = it },
                    label = { Text("Precio (CLP) *") },
                    placeholder = { Text("Ej: 45990") },
                    leadingIcon = {
                        Text("$", modifier = Modifier.padding(start = 16.dp))
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = createState !is ProductoCreateState.Loading,
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        focusedBorderColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(16.dp)
                )

                OutlinedTextField(
                    value = imagen,
                    onValueChange = { imagen = it },
                    label = { Text("URL de Imagen (opcional)") },
                    placeholder = { Text("https://...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = createState !is ProductoCreateState.Loading,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        focusedBorderColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(16.dp)
                )

                // Campo de tipo
                ExposedDropdownMenuBox(
                    expanded = tipoExpanded,
                    onExpandedChange = { tipoExpanded = !tipoExpanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = tipo,
                        onValueChange = { tipo = it },
                        readOnly = true,
                        label = { Text("Tipo de Producto *") },
                        placeholder = { Text("Selecciona el tipo") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = tipoExpanded)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        enabled = createState !is ProductoCreateState.Loading,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                            focusedBorderColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(16.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = tipoExpanded,
                        onDismissRequest = { tipoExpanded = false }
                    ) {
                        tiposProducto.forEach { tipoOption ->
                            androidx.compose.material3.DropdownMenuItem(
                                text = { Text(tipoOption) },
                                onClick = {
                                    tipo = tipoOption
                                    tipoExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Botones
                if (createState is ProductoCreateState.Loading) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                } else {
                    Button(
                        onClick = {
                            val precioDouble = precio.toDoubleOrNull()
                            if (precioDouble != null && precioDouble > 0) {
                                // Obtener el correo del usuario actual (sincrónico si es posible)
                                var correoVendedor = usuarioActual
                                
                                // Si no está cargado, intentar obtenerlo ahora
                                if (correoVendedor.isNullOrBlank()) {
                                    coroutineScope.launch(kotlinx.coroutines.Dispatchers.IO) {
                                        try {
                                            val usuarios = usuarioDao.findAll()
                                            correoVendedor = usuarios.firstOrNull()?.correo
                                            android.util.Log.d("VistaAgregarPastel", "Usuario obtenido en onClick: $correoVendedor")
                                            
                                            if (correoVendedor.isNullOrBlank()) {
                                                android.util.Log.e("VistaAgregarPastel", "ERROR: No se pudo obtener el correo del usuario")
                                                kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                                                    Toast.makeText(
                                                        context,
                                                        "Error: No se pudo obtener tu información. Por favor, cierra sesión y vuelve a iniciar sesión.",
                                                        Toast.LENGTH_LONG
                                                    ).show()
                                                }
                                                return@launch
                                            }
                                            
                                            // Crear el producto después de obtener el usuario
                                            val producto = ProductoDTO(
                                                nombreProducto = nombrePastel,
                                                descripcion = descripcion.ifBlank { null },
                                                precio = precioDouble,
                                                imagen = imagen.ifBlank { null },
                                                correoVendedor = correoVendedor,
                                                tipo = tipo.ifBlank { null }
                                            )
                                            android.util.Log.d("VistaAgregarPastel", "Creando producto con correoVendedor: $correoVendedor")
                                            viewModel.crearProducto(producto)
                                        } catch (e: Exception) {
                                            android.util.Log.e("VistaAgregarPastel", "Error al obtener usuario en onClick: ${e.message}", e)
                                            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                                                Toast.makeText(
                                                    context,
                                                    "Error: No se pudo obtener tu información. Por favor, cierra sesión y vuelve a iniciar sesión.",
                                                    Toast.LENGTH_LONG
                                                ).show()
                                            }
                                        }
                                    }
                                } else {
                                    // Usuario ya cargado, crear producto directamente
                                    val producto = ProductoDTO(
                                        nombreProducto = nombrePastel,
                                        descripcion = descripcion.ifBlank { null },
                                        precio = precioDouble,
                                        imagen = imagen.ifBlank { null },
                                        correoVendedor = correoVendedor,
                                        tipo = tipo.ifBlank { null }
                                    )
                                    android.util.Log.d("VistaAgregarPastel", "Creando producto - nombre: $nombrePastel, correoVendedor: $correoVendedor, precio: $precioDouble")
                                    viewModel.crearProducto(producto)
                                }
                            } else {
                                Toast.makeText(
                                    context,
                                    "El precio debe ser un número válido mayor a 0",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        enabled = nombrePastel.isNotBlank() &&
                                precio.isNotBlank() &&
                                precio.toDoubleOrNull() != null &&
                                precio.toDoubleOrNull()!! > 0 &&
                                tipo.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "PUBLICAR PASTEL",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    TextButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Cancelar")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}