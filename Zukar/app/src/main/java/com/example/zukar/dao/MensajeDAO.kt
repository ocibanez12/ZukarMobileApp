package com.example.zukar.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.zukar.model.Mensaje

@Dao
interface MensajeDAO {
    @Query("SELECT * FROM mensaje")
    suspend fun findAll(): List<Mensaje>

    @Query("SELECT * FROM mensaje WHERE mensajeId = :id")
    suspend fun findById(id: Long): Mensaje?

    @Query("SELECT * FROM mensaje WHERE remitente = :remitente OR destinatario = :destinatario")
    suspend fun findByUsuario(remitente: String, destinatario: String): List<Mensaje>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(mensaje: Mensaje): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(mensajes: List<Mensaje>)

    @Update
    suspend fun update(mensaje: Mensaje)

    @Delete
    suspend fun delete(mensaje: Mensaje)

    @Query("DELETE FROM mensaje")
    suspend fun deleteAll()
}

