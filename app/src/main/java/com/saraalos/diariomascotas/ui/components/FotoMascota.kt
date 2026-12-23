package com.saraalos.diariomascotas.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import coil3.compose.AsyncImage

/**
 * Foto de la mascota recortada en círculo. Si no tiene foto muestra la huella por defecto.
 * Se usa en la tarjeta, el formulario y la ficha con distintos tamaños.
 *
 * @param foto URI de la foto en la galería (null si no tiene)
 * @param nombre para el contentDescription
 * @param tamano diámetro del círculo
 * @param modifier lo decide quien lo usa
 */

@Composable
fun FotoMascota (
    foto: String?,
    nombre: String,
    tamano: Dp,
    modifier: Modifier = Modifier
) {
    if (foto != null) {
        AsyncImage(
            model = foto,
            contentDescription = "Foto de $nombre",
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(tamano)
                .clip(CircleShape)
        )
    } else {
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier
                .size(tamano)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer)
        ) {
            Icon(
                imageVector = Icons.Default.Pets,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(tamano * 0.4f)
            )
        }
    }
}