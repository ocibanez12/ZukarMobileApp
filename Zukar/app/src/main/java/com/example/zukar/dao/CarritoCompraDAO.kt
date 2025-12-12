package com.example.zukar.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.zukar.model.CarritoCompra

@Dao
interface CarritoCompraDAO {
    @Query("SELECT * FROM carrito_compra")
    suspend fun findAll(): List<CarritoCompra>

    @Query("SELECT * FROM carrito_compra WHERE carritoCompraId = :id")
    suspend fun findById(id: String): CarritoCompra?

    @Query("SELECT * FROM carrito_compra WHERE usuarioId = :usuarioId")
    suspend fun findByUsuario(usuarioId: String): List<CarritoCompra>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(carrito: CarritoCompra): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(carritos: List<CarritoCompra>)

    @Update
    suspend fun update(carrito: CarritoCompra)

    @Delete
    suspend fun delete(carrito: CarritoCompra)

    @Query("DELETE FROM carrito_compra")
    suspend fun deleteAll()

    @Query("DELETE FROM carrito_compra WHERE usuarioId = :usuarioId")
    suspend fun deleteByUsuario(usuarioId: String)
}

