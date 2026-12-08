package com.saraalos.diariomascotas.data.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.saraalos.diariomascotas.data.Mascota
import kotlinx.coroutines.flow.Flow

@Dao
interface MascotaDao {
    @Insert
    suspend fun insertAll(vararg mascotas: Mascota)

    @Query("DELETE FROM mascota WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query ("SELECT * FROM mascota ORDER BY nombre")
    fun getAll(): Flow<List<Mascota>>

    @Query ("SELECT * FROM mascota WHERE id = :search")
    suspend fun getById(search: Long): Mascota?

    @Update
    suspend fun update(vararg mascotas: Mascota)
}