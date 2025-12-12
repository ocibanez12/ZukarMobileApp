package com.example.zukar.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.zukar.model.Valoracion

@Dao
interface ValoracionDAO {
    @Query("SELECT * FROM valoracion")
    suspend fun findAll(): List<Valoracion>

    @Query("SELECT * FROM valoracion WHERE valoracionId = :id")
    suspend fun findById(id: Long): Valoracion?

    @Query("SELECT * FROM valoracion WHERE usuarioId = :usuarioId")
    suspend fun findByUsuario(usuarioId: Long): List<Valoracion>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(valoracion: Valoracion): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(valoraciones: List<Valoracion>)

    @Update
    suspend fun update(valoracion: Valoracion)

    @Delete
    suspend fun delete(valoracion: Valoracion)

    @Query("DELETE FROM valoracion")
    suspend fun deleteAll()
}

