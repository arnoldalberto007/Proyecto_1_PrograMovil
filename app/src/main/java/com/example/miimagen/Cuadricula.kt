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
fun Cuadricula(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Fila 1
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(4.dp)
                    .background(Color(0xFFFFB3BA)),
                contentAlignment = Alignment.Center
            ) {
                Text("Caja 1", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(4.dp)
                    .background(Color(0xFFFFDFBA)),
                contentAlignment = Alignment.Center
            ) {
                Text("Caja 2", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Fila 2
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(4.dp)
                    .background(Color(0xFFFFFFB3)),
                contentAlignment = Alignment.Center
            ) {
                Text("Caja 3", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(4.dp)
                    .background(Color(0xFFBAFFC9)),
                contentAlignment = Alignment.Center
            ) {
                Text("Caja 4", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Fila 3
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(4.dp)
                    .background(Color(0xFFBAE1FF)),
                contentAlignment = Alignment.Center
            ) {
                Text("Caja 5", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(4.dp)
                    .background(Color(0xFFE8AEFF)),
                contentAlignment = Alignment.Center
            ) {
                Text("Caja 6", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
