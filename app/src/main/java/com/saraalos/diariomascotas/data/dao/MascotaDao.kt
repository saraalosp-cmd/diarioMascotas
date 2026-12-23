package com.saraalos.diariomascotas.data.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.saraalos.diariomascotas.data.Mascota
import kotlinx.coroutines.flow.Flow

/**
 * Acceso a la tabla mascota. Room genera la implementación al compilar.
 */

@Dao
interface MascotaDao {

    /** Inserta una mascota en la lista. Suspend porque Room no permite acceder a la base de datos desde el hilo principal. */
    @Insert
    suspend fun insertAll(vararg mascotas: Mascota)

    /** Elimina la mascota con ese id. */
    @Query("DELETE FROM mascota WHERE id = :id")
    suspend fun deleteById(id: Long)

    /** Devuelve todas las mascotas por nombre. Al ser Flow, emite de nuevo cada vez que la tabla cambia. */
    @Query ("SELECT * FROM mascota ORDER BY nombre")
    fun getAll(): Flow<List<Mascota>>

    /** Devuelve la mascota con ese id, o null si no existe. */
    @Query ("SELECT * FROM mascota WHERE id = :search")
    suspend fun getById(search: Long): Mascota?

    /** Actualiza la mascota cuyo id coincide con el de la mascota recibida. */
    @Update
    suspend fun update(vararg mascotas: Mascota)

    /** Masdcota con ese id: la ficha se actualiza sola al volver de editar. */
    @Query("SELECT * FROM mascota WHERE id = :id")
    fun getByIdFlow(id: Long): Flow<Mascota?>
}