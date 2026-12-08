package com.saraalos.diariomascotas.data

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import java.time.LocalDate

/**
 * Mascota del diario. Cada objeto es una fila de la tabla "mascota".
 *
 * La edad no se guarda: se calcula a partir de [fechaNacimiento].
 * El peso tampoco: vendrá de los registros del historial.
 */

@Entity(tableName = "mascota")
data class Mascota (
    @PrimaryKey (autoGenerate = true) val id: Long = 0L,
    @ColumnInfo val nombre: String,
    @ColumnInfo val especie: Especie,
    @ColumnInfo val raza: String = "Mestizo",
    @ColumnInfo val sexo: Sexo,
    @ColumnInfo (name = "fecha_nacimiento") val fechaNacimiento: LocalDate,
    // URI de la foto en la galería del móvil, null si no tiene foto
    @ColumnInfo val foto: String? = null,
)