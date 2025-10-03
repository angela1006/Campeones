package com.example.campeones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campeones.ui.theme.CampeonesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CampeonesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val campeones = listOf(
        Triple(R.drawable.annie, "Annie", "La hija de la oscuridad"),
        Triple(R.drawable.diana, "Diana", "El desdén de la Luna"),
        Triple(R.drawable.fizz, "Fizz", "El gamberro de las mareas"),
        Triple(R.drawable.irelia, "Irelia", "La Cuchilla Danzante"),
        Triple(R.drawable.leona, "Leona", "El Radiante Amanecer"),
        Triple(R.drawable.mordekaiser, "Mordekaiser", "El Renacido de Hierro"),
        Triple(R.drawable.neeko, "Neeko", "La Camaleón Curiosa"),
        Triple(R.drawable.senna, "Senna", "La Redentora y Centinela de Luz"),
        Triple(R.drawable.taric, "Taric", "El Escudo de Valoran"),
        Triple(R.drawable.teemo, "Teemo", "El Explorador Veloz"),
        Triple(R.drawable.vi, "Vi", "La Vigilante de Piltóver"),
        Triple(R.drawable.ziggs, "Ziggs", "Decano de Demoliciones")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 15.dp)
    ) {
        items(campeones) { (imagen, nombre, descripcion) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = imagen),
                    contentDescription = nombre,
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .size(55.dp)
                        .clip(CircleShape)
                )

                Column {
                    Text(
                        text = nombre,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = descripcion,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            androidx.compose.material3.Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                thickness = 1.dp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CampeonesTheme {
        Greeting("Android")
    }
}