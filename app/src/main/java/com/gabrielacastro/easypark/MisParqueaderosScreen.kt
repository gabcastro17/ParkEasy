package com.gabrielacastro.easypark

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun MisParqueaderosScreen(

    irARegistrar: () -> Unit,

    editarParqueadero: (Parqueadero) -> Unit,

    irAPerfil: () -> Unit

) {

    // FIREBASE
    val db = FirebaseFirestore.getInstance()

    val auth = FirebaseAuth.getInstance()

    // LISTA
    var listaParqueaderos by remember {

        mutableStateOf(listOf<Parqueadero>())
    }

    // LEER FIRESTORE
    LaunchedEffect(Unit) {

        val usuarioId = auth.currentUser?.uid ?: ""

        db.collection("parqueaderos")

            .whereEqualTo(
                "usuarioId",
                usuarioId
            )

            .addSnapshotListener { value, error ->

                if (error != null) {

                    return@addSnapshotListener
                }

                val nuevaLista = mutableListOf<Parqueadero>()

                value?.documents?.forEach { document ->

                    val parqueadero = document.toObject(

                        Parqueadero::class.java
                    )

                    if (parqueadero != null) {

                        nuevaLista.add(parqueadero)
                    }
                }

                listaParqueaderos = nuevaLista
            }
    }

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(

                onClick = {

                    irARegistrar()
                },

                containerColor = Color(0xFF0B2A73)

            ) {

                Icon(

                    imageVector = Icons.Default.Add,

                    contentDescription = null,

                    tint = Color.White
                )
            }
        },

        bottomBar = {

            NavigationBar(

                containerColor = Color.White
            ) {

                NavigationBarItem(

                    selected = true,

                    onClick = { },

                    icon = {

                        Icon(

                            imageVector = Icons.Default.Home,

                            contentDescription = null
                        )
                    },

                    label = {

                        Text("Inicio")
                    }
                )

                NavigationBarItem(

                    selected = false,

                    onClick = {

                        irAPerfil()
                    },

                    icon = {

                        Icon(

                            imageVector = Icons.Default.Person,

                            contentDescription = null
                        )
                    },

                    label = {

                        Text("Perfil")
                    }
                )
            }
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(padding)
                .padding(16.dp)

        ) {

            // TITULO
            Text(

                text = "Mis Parqueaderos",

                fontSize = 30.sp,

                fontWeight = FontWeight.Bold,

                color = Color(0xFF0B2A73)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // LISTA
            LazyColumn {

                items(listaParqueaderos) { parqueadero ->

                    Card(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 18.dp),

                        shape = RoundedCornerShape(22.dp),

                        colors = CardDefaults.cardColors(

                            containerColor = Color.White
                        ),

                        elevation = CardDefaults.cardElevation(

                            defaultElevation = 6.dp
                        )

                    ) {

                        Column(

                            modifier = Modifier.padding(14.dp)
                        ) {

                            // IMAGEN
                            if (parqueadero.imagenUri.isNotEmpty()) {

                                Image(

                                    painter = rememberAsyncImagePainter(
                                        parqueadero.imagenUri
                                    ),

                                    contentDescription = null,

                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(180.dp)
                                        .clip(
                                            RoundedCornerShape(18.dp)
                                        ),

                                    contentScale = ContentScale.Crop
                                )

                                Spacer(modifier = Modifier.height(12.dp))
                            }

                            // NOMBRE
                            Text(

                                text = parqueadero.nombre,

                                fontSize = 24.sp,

                                fontWeight = FontWeight.Bold,

                                color = Color(0xFF0B2A73)
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // DIRECCIÓN
                            Text(

                                text = parqueadero.direccion,

                                color = Color.Gray,

                                fontSize = 15.sp
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // PRECIO
                            Text(

                                text = "Precio: ${parqueadero.precio}",

                                color = Color(0xFF00A86B),

                                fontWeight = FontWeight.SemiBold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // VEHÍCULO
                            Text(

                                text = "Vehículo: ${parqueadero.vehiculo}",

                                color = Color.DarkGray
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // BOTÓN GESTIONAR
                            Button(

                                onClick = {

                                    editarParqueadero(
                                        parqueadero
                                    )
                                },

                                modifier = Modifier.fillMaxWidth(),

                                colors = ButtonDefaults.buttonColors(

                                    containerColor = Color(0xFF0B2A73)
                                ),

                                shape = RoundedCornerShape(14.dp)

                            ) {

                                Text("Gestionar")
                            }
                        }
                    }
                }
            }
        }
    }
}