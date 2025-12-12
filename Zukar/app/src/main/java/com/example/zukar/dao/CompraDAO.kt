package com.example.zukar.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.zukar.model.Compra

@Dao
interface CompraDAO {
    @Query("SELECT * FROM compra")
    suspend fun findAll(): List<Compra>

    @Query("SELECT * FROM compra WHERE compraId = :id")
    suspend fun findById(id: String): Compra?

    @Query("SELECT * FROM compra WHERE nombreUsuario = :nombreUsuario")
    suspend fun findByUsuario(nombreUsuario: String): List<Compra>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(compra: Compra): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(compras: List<Compra>)

    @Update
    suspend fun update(compra: Compra)

    @Delete
    suspend fun delete(compra: Compra)

    @Query("DELETE FROM compra")
    suspend fun deleteAll()
}

