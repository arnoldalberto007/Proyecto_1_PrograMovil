package com.example.miimagen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Columnas(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ejercicio Columnas", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        // Caja superior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .background(Color(0xFFFFD1DC)),
            contentAlignment = Alignment.Center
        ) {
            Text("Caja 1 (Centrada)", fontSize = 16.sp)
        }

        // Fila con 2 cajas
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color(0xFFE6E6FA)),
                contentAlignment = Alignment.TopStart
            ) {
                Text("Caja 2", fontSize = 14.sp, modifier = Modifier.padding(8.dp))
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color(0xFFD0F0C0)),
                contentAlignment = Alignment.BottomEnd
            ) {
                Text("Caja 3", fontSize = 14.sp, modifier = Modifier.padding(8.dp))
            }
        }

        // Caja inferior
        Box(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(80.dp)
                .background(Color(0xFFFFFACD)),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text("Caja 4", fontSize = 15.sp, modifier = Modifier.padding(end = 16.dp))
        }
    }
}
