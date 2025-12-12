package com.example.zukar.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.zukar.model.Usuario

@Dao
interface UsuarioDAO {
    @Query("SELECT * FROM usuario WHERE correo = :correo")
    suspend fun findByUsername(correo: String): Usuario?

    @Query("SELECT * FROM usuario")
    suspend fun findAll(): List<Usuario>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(usuario: Usuario): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(usuarios: List<Usuario>)

    @Delete
    suspend fun delete(usuario: Usuario)

    @Update
    suspend fun update(usuario: Usuario)

    @Query("DELETE FROM usuario")
    suspend fun deleteAll()
}