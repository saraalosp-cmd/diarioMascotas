package com.saraalos.diariomascotas.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes{
    @Serializable object Inicio: Routes()
}