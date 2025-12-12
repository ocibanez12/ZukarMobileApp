package com.example.zukar.network

import android.content.Context
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitProvider {

    // URL del backend
    // Para Emulador Android: http://10.0.2.2:8080/
    // Para Dispositivo Físico: http://[IP_DE_TU_COMPUTADORA]:8080/
    // Ejemplo: http://192.168.1.100:8080/
    // Para encontrar tu IP: En Windows ejecuta "ipconfig", en Linux/Mac ejecuta "ifconfig"
    private const val BASE_URL = "http://10.0.2.2:8080/"

    private var authInterceptor: AuthInterceptor? = null
    private var _client: OkHttpClient? = null

    fun initialize(context: Context) {
        if (authInterceptor == null) {
            authInterceptor = AuthInterceptor(context)
            // Recrear el client con el interceptor
            _client = null
        }
    }

    private val client: OkHttpClient
        get() {
            if (_client == null) {
                val logger = HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
                val builder = OkHttpClient.Builder()
                    .addInterceptor(logger)
                    .connectTimeout(30, TimeUnit.SECONDS) // Timeout de conexión aumentado a 30 segundos
                    .readTimeout(30, TimeUnit.SECONDS) // Timeout de lectura aumentado a 30 segundos
                    .writeTimeout(30, TimeUnit.SECONDS) // Timeout de escritura aumentado a 30 segundos
                
                // Agregar interceptor de autenticación si está inicializado
                authInterceptor?.let {
                    builder.addInterceptor(it)
                }
                
                _client = builder.build()
            }
            return _client!!
        }

    private val json by lazy {
        Json {
            ignoreUnknownKeys = true
            explicitNulls = false
        }
    }

    val retrofit: Retrofit
        get() {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

    fun <T> create(service: Class<T>): T = retrofit.create(service)
    inline fun <reified T> create(): T = retrofit.create(T::class.java)
    
    fun saveToken(token: String) {
        authInterceptor?.saveToken(token)
    }
    
    fun clearToken() {
        authInterceptor?.clearToken()
    }
}