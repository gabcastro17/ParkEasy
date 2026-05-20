package com.gabrielacastro.easypark

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(

    irABuscar: () -> Unit,
    irARegistro: () -> Unit

) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(70.dp))

        // Logo
        Box(

            modifier = Modifier
                .size(80.dp)
                .background(
                    color = Color(0xFF1E3A8A),
                    shape = RoundedCornerShape(20.dp)
                ),

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "P",
                color = Color.White,
                fontSize = 40.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "ParkEasy",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "La solución inteligente para estacionar y gestionar tus espacios.",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(50.dp))

        // Botón buscar parqueadero
        Card(

            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clickable {

                    irABuscar()
                },

            shape = RoundedCornerShape(18.dp)
        ) {

            Row(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),

                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(

                    modifier = Modifier
                        .size(60.dp)
                        .background(
                            Color(0xFF7CFFB2),
                            shape = RoundedCornerShape(50.dp)
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.DirectionsCar,
                        contentDescription = null
                    )
                }

                Spacer(modifier = Modifier.width(20.dp))

                Column {

                    Text(
                        text = "Busco Parqueadero",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "Encuentra un parqueadero seguro para tu vehien segundos.",
                        color = Color.Gray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        // Botón dueño
        Card(

            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clickable {

                    irARegistro()
                },

            shape = RoundedCornerShape(18.dp)
        ) {

            Row(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),

                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(

                    modifier = Modifier
                        .size(60.dp)
                        .background(
                            Color(0xFF1E3A5F),
                            shape = RoundedCornerShape(50.dp)
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = null,
                        tint = Color.White
                    )
                }

                Spacer(modifier = Modifier.width(20.dp))

                Column {

                    Text(
                        text = "Soy Dueño",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "Rentabiliza tu espacio y gestiona tus reservas fácilmente.",
                        color = Color.Gray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Al continuar, aceptas nuestros Términos de Servicio y Política de Privacidad.",
            color = Color.Gray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}
