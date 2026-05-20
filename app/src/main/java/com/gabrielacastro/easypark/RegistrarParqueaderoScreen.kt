package com.gabrielacastro.easypark
import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.google.android.gms.location.LocationServices
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.URL

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrarParqueaderoScreen(

    volver: () -> Unit

) {

    val context = LocalContext.current

    // FIREBASE
    val db = FirebaseFirestore.getInstance()

    val auth = FirebaseAuth.getInstance()

    // VARIABLES
    var nombre by remember {

        mutableStateOf("")
    }

    var direccion by remember {

        mutableStateOf("")
    }

    // SUGERENCIAS
    var sugerencias by remember {

        mutableStateOf(listOf<String>())
    }

    var precio by remember {

        mutableStateOf("")
    }

    var vehiculo by remember {

        mutableStateOf("Carro")
    }

    var latitud by remember {

        mutableStateOf(0.0)
    }

    var longitud by remember {

        mutableStateOf(0.0)
    }

    var imagenUri by remember {

        mutableStateOf("")
    }

    // SCROLL
    val scrollState = rememberScrollState()

    // UBICACIÓN
    val fusedLocationClient = remember {

        LocationServices.getFusedLocationProviderClient(context)
    }

    // GALERÍA
    val launcher = rememberLauncherForActivityResult(

        contract = ActivityResultContracts.GetContent()

    ) { uri: Uri? ->

        if (uri != null) {

            imagenUri = uri.toString()
        }
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .verticalScroll(scrollState)
            .padding(20.dp)

    ) {

        Spacer(modifier = Modifier.height(15.dp))

        // FLECHA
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

        Spacer(modifier = Modifier.height(10.dp))

        Text(

            text = "Registrar Parqueadero",

            style = MaterialTheme.typography.headlineSmall,

            color = Color(0xFF0B2A73)
        )

        Spacer(modifier = Modifier.height(25.dp))

        // NOMBRE
        OutlinedTextField(

            value = nombre,

            onValueChange = {

                nombre = it
            },

            label = {

                Text("Nombre")
            },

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

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)
        )

        // BUSCAR DIRECCIONES
        LaunchedEffect(direccion) {

            if (direccion.length > 3) {

                try {

                    val resultado = withContext(Dispatchers.IO) {

                        URL(

                            "https://nominatim.openstreetmap.org/search?q=Carrera+$direccion+Bucaramanga+Santander+Colombia&format=json"

                        ).readText()
                    }

                    val jsonArray = JSONArray(resultado)

                    val lista = mutableListOf<String>()

                    for (i in 0 until jsonArray.length()) {

                        val item = jsonArray.getJSONObject(i)

                        lista.add(

                            item.getString("display_name")
                        )
                    }

                    sugerencias = lista

                } catch (_: Exception) {

                }
            }
        }

        // MOSTRAR SUGERENCIAS
        sugerencias.take(5).forEach { sugerencia ->

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp),

                colors = CardDefaults.cardColors(

                    containerColor = Color.White
                )

            ) {

                Column {

                    Text(

                        text = sugerencia,

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),

                        color = Color.Black
                    )

                    TextButton(

                        onClick = {

                            direccion = sugerencia

                            sugerencias = emptyList()
                        }

                    ) {

                        Text("Seleccionar")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        // PRECIO
        OutlinedTextField(

            value = precio,

            onValueChange = {

                precio = it
            },

            label = {

                Text("Precio")
            },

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

        Spacer(modifier = Modifier.height(25.dp))

        // IMAGEN
        Button(

            onClick = {

                launcher.launch("image/*")
            },

            colors = ButtonDefaults.buttonColors(

                containerColor = Color(0xFF0B2A73)
            )

        ) {

            Icon(

                imageVector = Icons.Default.PhotoCamera,

                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Seleccionar Imagen")
        }

        Spacer(modifier = Modifier.height(15.dp))

        // MOSTRAR IMAGEN
        if (imagenUri.isNotEmpty()) {

            Image(

                painter = rememberAsyncImagePainter(imagenUri),

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp)),

                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        // UBICACIÓN
        Button(

            onClick = {

                if (

                    context.checkSelfPermission(
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED

                ) {

                    fusedLocationClient.lastLocation

                        .addOnSuccessListener { location: Location? ->

                            if (location != null) {

                                latitud = location.latitude

                                longitud = location.longitude

                                Toast.makeText(

                                    context,

                                    "Ubicación obtenida",

                                    Toast.LENGTH_SHORT

                                ).show()
                            }
                        }
                }
            },

            colors = ButtonDefaults.buttonColors(

                containerColor = Color(0xFF00A86B)
            )

        ) {

            Icon(

                imageVector = Icons.Default.LocationOn,

                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Usar mi ubicación actual")
        }

        Spacer(modifier = Modifier.height(30.dp))

        // BOTÓN GUARDAR
        Button(

            onClick = {

                // VALIDAR CAMPOS
                if (

                    nombre.isEmpty() ||
                    direccion.isEmpty() ||
                    precio.isEmpty()

                ) {

                    Toast.makeText(

                        context,

                        "Completa todos los campos",

                        Toast.LENGTH_SHORT

                    ).show()
                }

                else {

                    // ID ÚNICO
                    val id = db.collection("parqueaderos")
                        .document().id

                    // OBJETO PARQUEADERO
                    val parqueadero = Parqueadero(

                        id = id,

                        nombre = nombre,

                        direccion = direccion,

                        precio = precio,

                        vehiculo = vehiculo,

                        latitud = latitud,

                        longitud = longitud,

                        imagenUri = imagenUri,

                        usuarioId = auth.currentUser?.uid ?: ""
                    )

                    // GUARDAR EN FIRESTORE
                    db.collection("parqueaderos")

                        .document(id)

                        .set(parqueadero)

                        .addOnSuccessListener {

                            Toast.makeText(

                                context,

                                "Parqueadero registrado",

                                Toast.LENGTH_SHORT

                            ).show()

                            volver()
                        }

                        .addOnFailureListener {

                            Toast.makeText(

                                context,

                                "Error al guardar",

                                Toast.LENGTH_SHORT

                            ).show()
                        }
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

            Text("Guardar Parqueadero")
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}
