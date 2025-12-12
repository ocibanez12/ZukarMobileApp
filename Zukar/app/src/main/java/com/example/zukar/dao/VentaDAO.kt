package com.example.zukar.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.zukar.model.Venta

@Dao
interface VentaDAO {
    @Query("SELECT * FROM venta")
    suspend fun findAll(): List<Venta>

    @Query("SELECT * FROM venta WHERE ventaId = :id")
    suspend fun findById(id: Long): Venta?

    @Query("SELECT * FROM venta WHERE usuarioId = :usuarioId")
    suspend fun findByUsuario(usuarioId: Long): List<Venta>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(venta: Venta): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(ventas: List<Venta>)

    @Update
    suspend fun update(venta: Venta)

    @Delete
    suspend fun delete(venta: Venta)

    @Query("DELETE FROM venta")
    suspend fun deleteAll()
}

