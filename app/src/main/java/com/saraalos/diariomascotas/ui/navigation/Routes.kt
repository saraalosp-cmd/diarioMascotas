package com.saraalos.diariomascotas.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes{
    @Serializable object Inicio: Routes()
    @Serializable data class FormularioMascota (val mascotaId: Long = 0L): Routes()

}