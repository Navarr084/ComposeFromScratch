package com.example.composefromscratch.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


data class Pelicula(val titulo: String, val anio: Int)

val peliculas = listOf(
    Pelicula("DUNE", 2026),
    Pelicula("SONIC", 2020),
    Pelicula("MATRIX", 2024),
    Pelicula("HARRY POTTER", 2000),
    Pelicula("JURASSIC PARK", 1992),
    Pelicula("300", 2020),
    Pelicula("AVATAR", 2019),
    Pelicula("SUPERMAN", 2025),
    Pelicula("ESDLA", 2006),
    Pelicula("RAMBO", 2020),
    Pelicula("TERMINATOR", 2024),
    Pelicula("ROCKY", 2000),
    Pelicula("INDIANA JONES", 1992),
    Pelicula("STAR WARS", 2020),
    Pelicula("BATMAN", 2019),
    Pelicula("ARMA LETAL", 2025),
)

@Composable
fun FilaPelicula(pelicula: Pelicula) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(pelicula.titulo, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Año: ${pelicula.anio}", color = Color.Gray)
        }
    }
}

@Composable
fun Screen2() {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Screen 2", textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
        items(peliculas) { pelicula -> FilaPelicula(pelicula) }
    }
}