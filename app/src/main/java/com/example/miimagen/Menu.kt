package com.example.miimagen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Menu(modifier: Modifier = Modifier) {
    val opciones = listOf("Tarjetas", "Columnas", "Cuadrícula", "Imágenes")
    var seleccion by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFC8E6E8))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Menú superior
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            opciones.forEachIndexed { i, titulo ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(if (i == seleccion) Color(0xFF809BCE) else Color(0xFF95D8D1))
                        .clickable { seleccion = i },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = titulo,
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                }
            }
        }

        // Vista según opción seleccionada
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            when (seleccion) {
                0 -> Tarjetas()
                1 -> Columnas()
                2 -> Cuadricula()
                3 -> MyImagen()
            }
        }
    }
}
