
package com.example.miimagen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun myMenu(modifier: Modifier = Modifier) {

    // Opciones del menu
    val titulos = listOf(
        "Imagen",
        "Recuadros",
        "Cuadro1",
        "Cuadro2"
    )

    var opcionSeleccionada by remember {
        mutableIntStateOf(0)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFC8E6E8))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {

        // Menu debajo de la barra de bateria y hora
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            titulos.forEachIndexed { index, titulo ->

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(
                            if (index == opcionSeleccionada)
                                Color(0xFF809BCE)
                            else
                                Color(0xFF95D8D1)
                        )
                        .clickable {
                            opcionSeleccionada = index
                        },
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

        // Contenido de cada opcion
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {

            when (opcionSeleccionada) {

                // Inicio: imagen y texto
                0 -> Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Image(
                        painter = painterResource(
                            id = R.drawable.myimagen
                        ),
                        contentDescription = "Mi perrito",
                        modifier = Modifier
                            .size(250.dp)
                            .border(5.dp, Color.Black),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    Text(
                        text = "Bienvenidos a mi aplicación",
                        fontSize = 22.sp,
                        color = Color.Black
                    )
                }

                // Servicios
                1 -> Text(
                    text = "Nuestros servicios",
                    fontSize = 25.sp,
                    color = Color.Black
                )

                // Galeria
                2 -> Text(
                    text = "Galería de imágenes",
                    fontSize = 25.sp,
                    color = Color.Black
                )

                // Contacto
                3 -> Text(
                    text = "Información de contacto",
                    fontSize = 25.sp,
                    color = Color.Black
                )
            }
        }
    }
}
