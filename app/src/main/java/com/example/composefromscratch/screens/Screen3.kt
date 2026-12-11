package com.example.composefromscratch.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.composefromscratch.R


@Composable
fun Screen3() {
    var marcado by remember { mutableStateOf(false) }
    var nombre by remember { mutableStateOf("nombre") }
    var valorSlider by remember { mutableStateOf(50f) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "Screen 3", textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = marcado,
                onCheckedChange = { nuevo ->
                    marcado = nuevo
                })
            Text("Acepto las  condiciones")
        }

        OutlinedTextField(
            value = nombre,
            onValueChange = { nuevo -> nombre = nuevo },
            label = { Text("") }
        )
        Text("Hola, $nombre")

        Slider(
            value = valorSlider,
            onValueChange = { nuevo -> valorSlider = nuevo },
            valueRange = 0f..100f
        )
        Text("Valor: ${valorSlider.toInt()}")

        Image(
            painter = painterResource(R.drawable.java_imagen1),
            contentDescription = "Mi imagen",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .size(150.dp)
                .clip(CircleShape)
        )
    }


}
