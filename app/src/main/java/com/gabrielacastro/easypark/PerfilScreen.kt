package com.gabrielacastro.easypark

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun PerfilScreen(

    volver: () -> Unit,
    cerrarSesion: () -> Unit

) {

    val auth = FirebaseAuth.getInstance()

    val db = FirebaseFirestore.getInstance()

    var nombre by remember {

        mutableStateOf("")
    }

    var correo by remember {

        mutableStateOf("")
    }

    // CARGAR DATOS
    LaunchedEffect(Unit) {

        val userId = auth.currentUser?.uid ?: ""

        db.collection("usuarios")

            .document(userId)

            .get()

            .addOnSuccessListener { document ->

                nombre = document.getString("nombre") ?: ""

                correo = document.getString("correo") ?: ""
            }
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // TOP BAR
        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(

                onClick = {

                    volver()
                }

            ) {

                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = null
                )
            }

            Spacer(modifier = Modifier.width(5.dp))

            Text(
                text = "P",
                color = Color(0xFF0B2A73),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "ParkEasy",
                color = Color(0xFF0B2A73),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // CARD PERFIL
        Card(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            shape = RoundedCornerShape(20.dp)
        ) {

            Column(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(25.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(

                    modifier = Modifier
                        .size(100.dp)
                        .background(
                            Color(0xFFE8E6FF),
                            CircleShape
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Color(0xFF0B2A73),

                        modifier = Modifier.size(45.dp)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = nombre,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = correo,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(35.dp))

                // BOTÓN CERRAR SESIÓN
                Button(

                    onClick = {

                        auth.signOut()

                        cerrarSesion()
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    ),

                    shape = RoundedCornerShape(14.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.Logout,
                        contentDescription = null,
                        tint = Color.White
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = "Cerrar Sesión",
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // BOTTOM BAR
        Row(

            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(vertical = 14.dp),

            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            // INICIO
            Button(

                onClick = {

                    volver()
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF5F5F5)
                ),

                shape = RoundedCornerShape(14.dp),

                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 0.dp
                )

            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(
                        Icons.Default.Home,
                        contentDescription = null,
                        tint = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Inicio",
                        color = Color.Gray
                    )
                }
            }

            // PERFIL
            Button(

                onClick = { },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE8E6FF)
                ),

                shape = RoundedCornerShape(14.dp),

                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 0.dp
                )

            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = Color(0xFF0B2A73)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Perfil",
                        color = Color(0xFF0B2A73)
                    )
                }
            }
        }
    }
}