package com.saraalos.diariomascotas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.saraalos.diariomascotas.ui.screens.InicioScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Inicio
    ) {
        composable<Routes.Inicio> {
            InicioScreen(navController)
        }
    }
}