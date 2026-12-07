package com.saraalos.diariomascotas.data.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.saraalos.diariomascotas.data.Mascota

@Dao
interface MascotaDao {
    @Insert
    suspend fun insertAll(vararg mascotas: Mascota)

    @Delete
    suspend fun delete(mascotas: Mascota)

    @Query ("SELECT * FROM mascota")
    suspend fun getAll(): List<Mascota>

    @Query ("SELECT * FROM mascota WHERE id = :search")
    suspend fun getById(search: Long): Mascota?

    @Update
    suspend fun update(vararg mascotas: Mascota)
}