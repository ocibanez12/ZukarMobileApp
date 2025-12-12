package com.example.zukar.repository

import com.example.zukar.api.ApiService
import com.example.zukar.db.ZukarDB
import com.example.zukar.model.LoginDTO
import com.example.zukar.model.LoginResponse
import com.example.zukar.model.Usuario
import com.example.zukar.model.UsuarioDTO
import com.example.zukar.network.RetrofitProvider
import retrofit2.Response

class UsuarioRepository(private val db: ZukarDB) {

    private val api: ApiService = RetrofitProvider.create()

    // dao local para cache
    private val usuarioDao = db.usuarioDAO()

    // Login con backend
    suspend fun validarCredenciales(loginDTO: LoginDTO): Response<LoginResponse> {
        val response = api.login(loginDTO)

        // guardar localmente
        if (response.isSuccessful && response.body() != null) {
            val loginResponse = response.body()!!
            val usuario = loginResponse.usuario
            android.util.Log.d("UsuarioRepository", "LoginResponse recibido - token: ${loginResponse.token.take(20)}..., correo: '${usuario.correo}', nombre: '${usuario.nombre}', rut: '${usuario.rut}'")
            
            // Guardar el token JWT para autenticación
            com.example.zukar.network.RetrofitProvider.saveToken(loginResponse.token)
            android.util.Log.d("UsuarioRepository", "Token JWT guardado para autenticación")
            
            // Validar que el correo no esté vacío
            val correo = usuario.correo?.trim() ?: ""
            if (correo.isBlank()) {
                android.util.Log.e("UsuarioRepository", "ERROR: El correo del usuario está vacío o null")
                return response
            }
            
            // Limpiar usuarios anteriores antes de insertar el nuevo
            usuarioDao.deleteAll()
            val usuarioLocal = Usuario(
                correo = correo,
                contrasena = usuario.contrasena?.trim() ?: ""
            )
            val id = usuarioDao.insert(usuarioLocal)
            android.util.Log.d("UsuarioRepository", "Usuario guardado con ID: $id, correo: '${usuarioLocal.correo}'")
            
            // Verificar que se guardó correctamente
            val usuariosGuardados = usuarioDao.findAll()
            android.util.Log.d("UsuarioRepository", "Usuarios en BD después de guardar: ${usuariosGuardados.size}")
            usuariosGuardados.forEach { u ->
                android.util.Log.d("UsuarioRepository", "Usuario en BD - ID: ${u.id}, correo: '${u.correo}'")
            }
        } else {
            android.util.Log.e("UsuarioRepository", "Error: respuesta no exitosa (${response.code()}) o body null")
        }
        return response
    }

    // Registrar usuario en backend y guardar local
    suspend fun registrarUsuario(usuarioDTO: UsuarioDTO): Response<UsuarioDTO> {
        val response = api.registrarUsuario(usuarioDTO)
        if (response.isSuccessful && response.body() != null) {
            val usuario = response.body()!!
            android.util.Log.d("UsuarioRepository", "Registrando usuario - correo: '${usuario.correo}', nombre: '${usuario.nombre}'")
            
            // Validar que el correo no esté vacío
            val correo = usuario.correo?.trim() ?: ""
            if (correo.isBlank()) {
                android.util.Log.e("UsuarioRepository", "ERROR: El correo del usuario está vacío o null")
                return response
            }
            
            // Limpiar usuarios anteriores antes de insertar el nuevo
            usuarioDao.deleteAll()
            val usuarioLocal = Usuario(
                correo = correo,
                contrasena = usuario.contrasena?.trim() ?: ""
            )
            val id = usuarioDao.insert(usuarioLocal)
            android.util.Log.d("UsuarioRepository", "Usuario registrado con ID: $id, correo: '${usuarioLocal.correo}'")
            
            // Verificar que se guardó correctamente
            val usuariosGuardados = usuarioDao.findAll()
            android.util.Log.d("UsuarioRepository", "Usuarios en BD después de registrar: ${usuariosGuardados.size}")
        } else {
            android.util.Log.e("UsuarioRepository", "Error: respuesta no exitosa (${response.code()}) o body null")
        }
        return response
    }
}
