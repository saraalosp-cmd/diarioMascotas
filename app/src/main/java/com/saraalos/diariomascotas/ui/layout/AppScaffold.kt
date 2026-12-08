package com.saraalos.diariomascotas.ui.layout

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.saraalos.diariomascotas.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    title:String,
    navController: NavController,
    actions: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    content: @Composable (paddingValues: PaddingValues) -> Unit
) {
    Scaffold (
        topBar = {
            TopAppBar(
                title = {
                    Text (
                        text = title,
                        style = MaterialTheme.typography.titleLarge
                    )
                },

                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = {
                            navController.popBackStack()
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver"
                            )
                        }
                    }
                },

                actions = { actions() }
            )
        },
        floatingActionButton = floatingActionButton
    ) {
        paddingValues -> content(paddingValues)
    }
}
