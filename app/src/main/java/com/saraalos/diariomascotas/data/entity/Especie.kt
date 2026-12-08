package com.saraalos.diariomascotas.data

/**
 * Especies que se pueden elegir para una mascota.
 * Es un enum para que los valores sean siempre los mismos.
 * Room guarda el nombre del valor; [texto] es lo que se muestra en pantalla.
 */

enum class Especie (val texto: String) {
    PERRO("Perro"),
    GATO("Gato"),
    CONEJO("Conejo"),
    ROEDOR("Roedor"),
    AVE("Ave"),
    REPTIL("Reptil"),
    OTRO("Otro")
}