package com.example.campeones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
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
        R.drawable.annie to "Annie",
        R.drawable.diana to "Diana",
        R.drawable.fizz to "Fizz",
        R.drawable.irelia to "Irelia",
        R.drawable.leona to "Leona",
        R.drawable.mordekaiser to "Mordekaiser",
        R.drawable.neeko to "Neeko",
        R.drawable.senna to "Senna",
        R.drawable.taric to "Taric",
        R.drawable.teemo to "Teemo",
        R.drawable.vi to "Vi",
        R.drawable.ziggs to "Ziggs v "
    )
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 15.dp)
    ) {
        items(campeones) { (imagen, nombre) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    modifier = Modifier
                        .padding(horizontal = 15.dp)
                        .size(55.dp)
                        .clip(CircleShape),
                    painter = painterResource(id = imagen),
                    contentDescription = nombre
                )
                Text(
                    modifier = Modifier.height(29.dp),
                    text = nombre
                )
            }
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