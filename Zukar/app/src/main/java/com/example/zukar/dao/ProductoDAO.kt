package com.example.zukar.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.zukar.model.Producto

@Dao
interface ProductoDAO {
    @Query("SELECT * FROM producto")
    suspend fun findAll(): List<Producto>

    @Query("SELECT * FROM producto WHERE idProducto = :id")
    suspend fun findById(id: Long): Producto?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(producto: Producto): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(productos: List<Producto>)

    @Update
    suspend fun update(producto: Producto)

    @Delete
    suspend fun delete(producto: Producto)

    @Query("DELETE FROM producto")
    suspend fun deleteAll()
}

