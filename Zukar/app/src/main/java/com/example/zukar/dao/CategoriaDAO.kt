package com.example.zukar.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.zukar.model.Categoria

@Dao
interface CategoriaDAO {
    @Query("SELECT * FROM categoria")
    suspend fun findAll(): List<Categoria>

    @Query("SELECT * FROM categoria WHERE id = :id")
    suspend fun findById(id: Long): Categoria?

    @Query("SELECT * FROM categoria WHERE nombre = :nombre")
    suspend fun findByNombre(nombre: String): Categoria?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(categoria: Categoria): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(categorias: List<Categoria>)

    @Update
    suspend fun update(categoria: Categoria)

    @Delete
    suspend fun delete(categoria: Categoria)

    @Query("DELETE FROM categoria")
    suspend fun deleteAll()
}

