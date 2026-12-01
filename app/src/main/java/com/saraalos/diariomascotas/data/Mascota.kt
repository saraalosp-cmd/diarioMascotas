package com.saraalos.diariomascotas.data

import java.time.LocalDate

data class Mascota (
    val id: Long = 0L,
    val nombre: String,
    val especie: String,
    val raza: String = "Mestizo",
    val sexo: Sexo,
    val fechaNacimiento: LocalDate,
    val foto: String? = null,
)