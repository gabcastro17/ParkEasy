package com.gabrielacastro.easypark

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun EditarParqueaderoScreen(

    parqueadero: Parqueadero,

    volver: () -> Unit

) {

    val context = LocalContext.current

    val db = FirebaseFirestore.getInstance()

    var nombre by remember {

        mutableStateOf(parqueadero.nombre)
    }

    var direccion by remember {

        mutableStateOf(parqueadero.direccion)
    }

    var precio by remember {

        mutableStateOf(parqueadero.precio)
    }

    var vehiculo by remember {

        mutableStateOf(parqueadero.vehiculo)
    }

    var imagenUri by remember {

        mutableStateOf<Uri?>(
            if (parqueadero.imagenUri.isNotEmpty())
                Uri.parse(parqueadero.imagenUri)
            else
                null
        )
    }

    val focusManager = LocalFocusManager.current

    // GALERÍA
    val launcher = rememberLauncherForActivityResult(

        contract = ActivityResultContracts.GetContent()

    ) { uri ->

        if (uri != null) {

            imagenUri = uri
        }
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .verticalScroll(rememberScrollState())
            .padding(20.dp)

    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // TOP BAR
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(

                onClick = {

                    volver()
                }
            ) {

                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = null
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "Editar Parqueadero",
                fontSize = 24.sp,
                color = Color(0xFF0B2A73)
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        // IMAGEN
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color.LightGray)
                .clickable {

                    launcher.launch("image/*")
                },

            contentAlignment = Alignment.Center
        ) {

            if (imagenUri == null) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(
                        Icons.Default.Photo,
                        contentDescription = null,
                        modifier = Modifier.size(50.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("Sin imagen")
                }
            }

            else {

                Image(

                    painter = rememberAsyncImagePainter(imagenUri),

                    contentDescription = null,

                    modifier = Modifier.fillMaxSize(),

                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // NOMBRE
        OutlinedTextField(

            value = nombre,

            onValueChange = {

                nombre = it
            },

            label = {

                Text("Nombre")
            },

            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            ),

            keyboardActions = KeyboardActions(

                onDone = {

                    focusManager.clearFocus()
                }
            ),

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        // DIRECCIÓN
        OutlinedTextField(

            value = direccion,

            onValueChange = {

                direccion = it
            },

            label = {

                Text("Dirección")
            },

            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            ),

            keyboardActions = KeyboardActions(

                onDone = {

                    focusManager.clearFocus()
                }
            ),

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        // PRECIO
        OutlinedTextField(

            value = precio,

            onValueChange = {

                precio = it
            },

            label = {

                Text("Precio por hora")
            },

            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            ),

            keyboardActions = KeyboardActions(

                onDone = {

                    focusManager.clearFocus()
                }
            ),

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        // VEHÍCULO
        Text(

            text = "Tipo de vehículo",

            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row {

            FilterChip(

                selected = vehiculo == "Carro",

                onClick = {

                    vehiculo = "Carro"
                },

                label = {

                    Text("Carro")
                }
            )

            Spacer(modifier = Modifier.width(10.dp))

            FilterChip(

                selected = vehiculo == "Moto",

                onClick = {

                    vehiculo = "Moto"
                },

                label = {

                    Text("Moto")
                }
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // ACTUALIZAR
        Button(

            onClick = {

                val parqueaderoActualizado = hashMapOf(

                    "nombre" to nombre,

                    "direccion" to direccion,

                    "precio" to precio,

                    "vehiculo" to vehiculo,

                    "imagenUri" to (imagenUri?.toString() ?: "")
                )

                db.collection("parqueaderos")

                    .document(parqueadero.id)

                    .update(parqueaderoActualizado as Map<String, Any>)

                    .addOnSuccessListener {

                        Toast.makeText(

                            context,

                            "Parqueadero actualizado",

                            Toast.LENGTH_SHORT

                        ).show()

                        volver()
                    }

                    .addOnFailureListener {

                        Toast.makeText(

                            context,

                            "Error al actualizar",

                            Toast.LENGTH_SHORT

                        ).show()
                    }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0B2A73)
            ),

            shape = RoundedCornerShape(14.dp)
        ) {

            Text("Actualizar")
        }

        Spacer(modifier = Modifier.height(15.dp))

        // ELIMINAR
        Button(

            onClick = {

                db.collection("parqueaderos")

                    .document(parqueadero.id)

                    .delete()

                    .addOnSuccessListener {

                        Toast.makeText(

                            context,

                            "Parqueadero eliminado",

                            Toast.LENGTH_SHORT

                        ).show()

                        volver()
                    }

                    .addOnFailureListener {

                        Toast.makeText(

                            context,

                            "Error al eliminar",

                            Toast.LENGTH_SHORT

                        ).show()
                    }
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
                Icons.Default.Delete,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text("Eliminar Parqueadero")
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}
