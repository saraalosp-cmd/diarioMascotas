package com.saraalos.diariomascotas.data

/**
 * Sexo de la mascota.
 * Room guarda el nombre del valor; [texto] es lo que se muestra en pantalla.
 */

enum class Sexo (val texto: String){
    MACHO("Macho"),
    HEMBRA("Hembra")
}