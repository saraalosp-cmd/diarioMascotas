package com.saraalos.diariomascotas.data

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "mascota")
data class Mascota (
    @PrimaryKey (autoGenerate = true) val id: Long = 0L,
    @ColumnInfo val nombre: String,
    @ColumnInfo val especie: Especie,
    @ColumnInfo val raza: String = "Mestizo",
    @ColumnInfo val sexo: Sexo,
    @ColumnInfo (name = "fecha_nacimiento") val fechaNacimiento: LocalDate,
    @ColumnInfo val foto: String? = null,
)