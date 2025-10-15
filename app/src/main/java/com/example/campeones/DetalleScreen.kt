package com.example.campeones

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(
    nombreCampeon: String?,
    descripcionCampeon: String?,
    idImagen: Int? // <-- Firma única para evitar el error de sobrecarga
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(nombreCampeon ?: "Detalle del Campeón") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Imagen: grande, circular y centrada
            if (idImagen != null && idImagen != 0) {
                Image(
                    painter = painterResource(id = idImagen),
                    contentDescription = nombreCampeon,
                    modifier = Modifier
                        .padding(bottom = 24.dp)
                        .size(200.dp)
                        .clip(CircleShape)
                )
            }

            // Nombre
            Text(
                text = nombreCampeon ?: "Campeón Desconocido",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Descripción (Decodificada)
            Text(
                text = descripcionCampeon ?: "No hay descripción disponible.",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
        }
    }
}