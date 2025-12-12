package com.example.zukar.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.zukar.dao.CarritoCompraDAO
import com.example.zukar.dao.CategoriaDAO
import com.example.zukar.dao.CompraDAO
import com.example.zukar.dao.MensajeDAO
import com.example.zukar.dao.ProductoDAO
import com.example.zukar.dao.UsuarioDAO
import com.example.zukar.dao.ValoracionDAO
import com.example.zukar.dao.VentaDAO
import com.example.zukar.model.CarritoCompra
import com.example.zukar.model.Categoria
import com.example.zukar.model.Compra
import com.example.zukar.model.Mensaje
import com.example.zukar.model.Producto
import com.example.zukar.model.Usuario
import com.example.zukar.model.Valoracion
import com.example.zukar.model.Venta

@Database(
    entities = [
        Usuario::class,
        Producto::class,
        Mensaje::class,
        Compra::class,
        Venta::class,
        CarritoCompra::class,
        Categoria::class,
        Valoracion::class
    ],
    version = 2,
    exportSchema = false
)
abstract class ZukarDB : RoomDatabase() {

    abstract fun usuarioDAO(): UsuarioDAO
    abstract fun productoDAO(): ProductoDAO
    abstract fun mensajeDAO(): MensajeDAO
    abstract fun compraDAO(): CompraDAO
    abstract fun ventaDAO(): VentaDAO
    abstract fun carritoCompraDAO(): CarritoCompraDAO
    abstract fun categoriaDAO(): CategoriaDAO
    abstract fun valoracionDAO(): ValoracionDAO

    companion object {
        @Volatile
        private var INSTANCE: ZukarDB? = null

        fun get(context: Context): ZukarDB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ZukarDB::class.java,
                    "zukar_db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true) // Permite migraciones destructivas para desarrollo
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
