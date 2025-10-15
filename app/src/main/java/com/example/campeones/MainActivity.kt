package com.example.campeones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.campeones.ui.theme.CampeonesTheme
import java.net.URLDecoder
import java.net.URLEncoder

// ----------------------------------------------------
// RUTAS DE NAVEGACIÓN
// ----------------------------------------------------
object Rutas {
    const val LISTA = "lista_campeones"
    const val DETALLE = "detalle_campeon/{nombre}/{descripcion}/{idImagen}"
}

// ----------------------------------------------------
// DATOS
// ----------------------------------------------------
val campeones = listOf(
    Campeon(R.drawable.annie, "Annie", "La hija de la oscuridad"),
    Campeon(R.drawable.diana, "Diana", "El desdén de la Luna"),
    Campeon(R.drawable.fizz, "Fizz", "El gamberro de las mareas"),
    Campeon(R.drawable.irelia, "Irelia", "La cuchilla danzante"),
    Campeon(R.drawable.leona, "Leona", "El radiante amanecer"),
    Campeon(R.drawable.mordekaiser, "Mordekaiser", "El renacido del hierro"),
    Campeon(R.drawable.neeko, "Neeko", "La camaleón curiosa"),
    Campeon(R.drawable.senna, "Senna", "La redentora y centinela de luz"),
    Campeon(R.drawable.taric, "Taric", "El escudo de valoran"),
    Campeon(R.drawable.teemo, "Teemo", "El explorador veloz"),
    Campeon(R.drawable.vi, "Vi", "La vigilante de piltóver"),
    Campeon(R.drawable.ziggs, "Ziggs", "Decano de demoliciones"),
)

// ----------------------------------------------------
// MAIN ACTIVITY Y NAV GRAPH
// ----------------------------------------------------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CampeonesTheme {
                NavGraph()
            }
        }
    }
}


@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.LISTA
    ) {
        composable(Rutas.LISTA) {
            ListaScreen(navController = navController)
        }

        composable(
            route = Rutas.DETALLE,
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("descripcion") { type = NavType.StringType },
                navArgument("idImagen") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val nombreCodificado = backStackEntry.arguments?.getString("nombre")
            val descripcionCodificada = backStackEntry.arguments?.getString("descripcion")
            val idImagen = backStackEntry.arguments?.getInt("idImagen")

            // Decodificación manual para arreglar los signos '+' en la URL
            val nombre = nombreCodificado?.let { URLDecoder.decode(it, "UTF-8") }
            val descripcion = descripcionCodificada?.let { URLDecoder.decode(it, "UTF-8") }

            DetalleScreen(
                nombreCampeon = nombre,
                descripcionCampeon = descripcion,
                idImagen = idImagen
            )
        }
    }
}

// ----------------------------------------------------
// PANTALLA DE LISTA (LISTASCREEN)
// ----------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaScreen(navController: NavController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Lista de Campeones") }) },
        modifier = Modifier.fillMaxSize()
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(vertical = 15.dp)
        ) {
            items(campeones) { campeon ->
                CampeonItem(
                    campeon = campeon,
                    onItemClick = {
                        // Codificación al enviar
                        val nombreUrl = URLEncoder.encode(campeon.nombre, "UTF-8")
                        val descripcionUrl = URLEncoder.encode(campeon.descripcion, "UTF-8")

                        navController.navigate("detalle_campeon/$nombreUrl/$descripcionUrl/${campeon.idImagen}")
                    }
                )
            }
        }
    }
}

// ----------------------------------------------------
// COMPONENTE DE ELEMENTO DE LISTA (CAMPEONITEM)
// ----------------------------------------------------
@Composable
fun CampeonItem(campeon: Campeon, onItemClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onItemClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = campeon.idImagen),
            contentDescription = campeon.nombre,
            modifier = Modifier
                .padding(end = 16.dp)
                .size(55.dp)
                .clip(CircleShape)
        )

        Column {
            Text(
                text = campeon.nombre,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = campeon.descripcion,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
    Divider(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        thickness = 1.dp
    )
}