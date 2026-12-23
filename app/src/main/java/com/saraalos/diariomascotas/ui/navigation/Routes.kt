package com.saraalos.diariomascotas.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Rutas de la app, cada pantalla tiene la suya.
 * - object: rutas que no necesitan datos.
 * - data class: rutas que llevan información.
 * @Serializable permite a Navigation Compose pasar las rutas con sus datos de forma segura.
 */

@Serializable
sealed class Routes{

    /** Lista de mascotas */
    @Serializable object Inicio: Routes()

    /** Formulario de mascota: mascotaId = 0 para crear una nueva, o el id de la que se edita. */
    @Serializable data class FormularioMascota (val mascotaId: Long = 0L): Routes()

    /** Ficha de una mascota: necesita su id para saber cuál mostrar. */
    @Serializable data class Ficha(val mascotaId: Long): Routes()
}