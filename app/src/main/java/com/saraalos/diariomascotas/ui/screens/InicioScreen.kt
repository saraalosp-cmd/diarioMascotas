package com.saraalos.diariomascotas.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.saraalos.diariomascotas.R
import com.saraalos.diariomascotas.ui.screens.layout.AppScaffold

@Composable
fun InicioScreen (navController: NavController) {
    AppScaffold(
        title = stringResource(id = R.string.inicio),
        navController = navController
    ) {paddingValues ->

        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(id = R.string.lista)
            )
        }
    }
}