package com.example.zukar.api

import com.example.zukar.model.CarritoCompraDTO
import com.example.zukar.model.CategoriaDTO
import com.example.zukar.model.ComunaDTO
import com.example.zukar.model.ComunaResponse
import com.example.zukar.model.CompraDTO
import com.example.zukar.model.ConversacionDTO
import com.example.zukar.model.LoginDTO
import com.example.zukar.model.LoginResponse
import com.example.zukar.model.MensajeDTO
import com.example.zukar.model.MensajeResponse
import com.example.zukar.model.ProductoDTO
import com.example.zukar.model.RegionDTO
import com.example.zukar.model.UsuarioDTO
import com.example.zukar.model.ValoracionDTO
import com.example.zukar.model.ValoracionResponse
import com.example.zukar.model.VentaDTO
import com.example.zukar.model.VentaResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    // Usuario endpoints
    @POST("usuario/login")
    suspend fun login(@Body loginDTO: LoginDTO): Response<LoginResponse>

    @POST("usuario")
    suspend fun registrarUsuario(@Body usuarioDTO: UsuarioDTO): Response<UsuarioDTO>

    @GET("usuario")
    suspend fun listarUsuarios(): Response<List<UsuarioDTO>>

    // Productos endpoints
    @GET("api/productos")
    suspend fun obtenerProductos(): Response<List<ProductoDTO>>

    @GET("api/productos/mis-productos")
    suspend fun obtenerMisProductos(): Response<List<ProductoDTO>>

    @GET("api/productos/{id}")
    suspend fun obtenerProducto(@Path("id") id: Long): Response<ProductoDTO>

    @POST("api/productos")
    suspend fun crearProducto(@Body producto: ProductoDTO): Response<ProductoDTO>

    @PUT("api/productos/{id}")
    suspend fun actualizarProducto(@Path("id") id: Long, @Body producto: ProductoDTO): Response<ProductoDTO>

    @DELETE("api/productos/{id}")
    suspend fun eliminarProducto(@Path("id") id: Long): Response<Unit>

    // Mensajes endpoints
    @GET("api/mensajes")
    suspend fun obtenerMensajes(): Response<List<MensajeResponse>>

    @GET("api/mensajes/conversaciones")
    suspend fun obtenerConversaciones(): Response<List<ConversacionDTO>>

    @GET("api/mensajes/conversacion/{otroUsuarioCorreo}")
    suspend fun obtenerMensajesConversacion(@Path("otroUsuarioCorreo") otroUsuarioCorreo: String): Response<List<MensajeResponse>>

    @POST("api/mensajes")
    suspend fun crearMensaje(@Body mensaje: MensajeDTO): Response<MensajeResponse>

    // Compra endpoints
    @GET("api/compras")
    suspend fun obtenerCompras(): Response<List<CompraDTO>>

    @GET("api/compras/{id}")
    suspend fun obtenerCompra(@Path("id") id: Long): Response<CompraDTO>

    @POST("api/compras")
    suspend fun crearCompra(@Body compra: CompraDTO): Response<CompraDTO>

    @DELETE("api/compras/{id}")
    suspend fun eliminarCompra(@Path("id") id: Long): Response<Unit>

    // Venta endpoints
    @GET("api/ventas")
    suspend fun obtenerVentas(): Response<List<VentaResponse>>

    @GET("api/ventas/{id}")
    suspend fun obtenerVenta(@Path("id") id: Long): Response<VentaResponse>

    @POST("api/ventas")
    suspend fun crearVenta(@Body venta: VentaDTO): Response<VentaResponse>

    // CarritoCompra endpoints
    @GET("api/carritos")
    suspend fun obtenerCarritos(): Response<List<CarritoCompraDTO>>

    @GET("api/carritos/{id}")
    suspend fun obtenerCarrito(@Path("id") id: Long): Response<CarritoCompraDTO>

    @POST("api/carritos")
    suspend fun crearCarrito(@Body carrito: CarritoCompraDTO): Response<CarritoCompraDTO>

    @DELETE("api/carritos/{id}")
    suspend fun eliminarCarrito(@Path("id") id: Long): Response<Unit>

    // Categoria endpoints
    @GET("api/categorias")
    suspend fun obtenerCategorias(): Response<List<CategoriaDTO>>

    @GET("api/categorias/{id}")
    suspend fun obtenerCategoria(@Path("id") id: Long): Response<CategoriaDTO>

    @POST("api/categorias")
    suspend fun crearCategoria(@Body categoria: CategoriaDTO): Response<CategoriaDTO>

    @DELETE("api/categorias/{id}")
    suspend fun eliminarCategoria(@Path("id") id: Long): Response<Unit>

    // Valoracion endpoints
    @GET("api/valoraciones")
    suspend fun obtenerValoraciones(): Response<List<ValoracionResponse>>

    @GET("api/valoraciones/{id}")
    suspend fun obtenerValoracion(@Path("id") id: Long): Response<ValoracionResponse>

    @POST("api/valoraciones")
    suspend fun crearValoracion(@Body valoracion: ValoracionDTO): Response<ValoracionResponse>

    @DELETE("api/valoraciones/{id}")
    suspend fun eliminarValoracion(@Path("id") id: Long): Response<Unit>

    // Comuna endpoints
    @GET("api/comunas")
    suspend fun obtenerComunas(): Response<List<ComunaResponse>>

    @POST("api/comunas")
    suspend fun crearComuna(@Body comuna: ComunaDTO): Response<ComunaResponse>

    // Region endpoints
    @POST("region")
    suspend fun crearRegion(@Body region: RegionDTO): Response<RegionDTO>
}
