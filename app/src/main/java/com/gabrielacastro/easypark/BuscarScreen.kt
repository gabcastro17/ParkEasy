package com.gabrielacastro.easypark
import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.view.ViewGroup
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.app.ActivityCompat
import coil.compose.rememberAsyncImagePainter
import com.google.android.gms.location.*
import com.google.firebase.firestore.FirebaseFirestore
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.CustomZoomButtonsController
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import kotlin.math.*

@SuppressLint("MissingPermission")
@Composable
fun BuscarScreen(

    volver: () -> Unit

) {

    val context = LocalContext.current

    // FIREBASE
    val db = FirebaseFirestore.getInstance()

    // LISTA FIREBASE
    var listaParqueaderos by remember {

        mutableStateOf(listOf<Parqueadero>())
    }

    // MAPVIEW
    val mapView = remember {

        MapView(context)
    }

    // LEER FIREBASE
    LaunchedEffect(Unit) {

        db.collection("parqueaderos")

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

    var ubicacionUsuario by remember {

        mutableStateOf(
            GeoPoint(
                7.1193,
                -73.1227
            )
        )
    }

    val fusedLocationClient = remember {

        LocationServices.getFusedLocationProviderClient(context)
    }

    // UBICACIÓN EN TIEMPO REAL
    LaunchedEffect(Unit) {

        if (

            ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {

            val locationRequest = LocationRequest.Builder(

                Priority.PRIORITY_HIGH_ACCURACY,

                3000

            ).build()

            val locationCallback = object : LocationCallback() {

                override fun onLocationResult(result: LocationResult) {

                    val location = result.lastLocation

                    if (location != null) {

                        ubicacionUsuario = GeoPoint(

                            location.latitude,
                            location.longitude
                        )
                    }
                }
            }

            fusedLocationClient.requestLocationUpdates(

                locationRequest,

                locationCallback,

                context.mainLooper
            )
        }
    }

    // PARQUEADEROS MÁS CERCANOS
    val parqueaderosCercanos = listaParqueaderos.sortedBy {

        calcularDistancia(

            ubicacionUsuario.latitude,
            ubicacionUsuario.longitude,

            it.latitud,
            it.longitud
        )
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // MAPA
        AndroidView(

            modifier = Modifier.fillMaxSize(),

            factory = { context ->

                Configuration.getInstance().load(
                    context,
                    context.getSharedPreferences(
                        "osmdroid",
                        0
                    )
                )

                val map = mapView

                map.setTileSource(TileSourceFactory.MAPNIK)

                // ZOOM
                map.setMultiTouchControls(true)

                map.zoomController.setVisibility(

                    CustomZoomButtonsController.Visibility.SHOW_AND_FADEOUT
                )

                map.controller.setZoom(17.0)

                map.controller.setCenter(ubicacionUsuario)

                map.layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )

                map
            },

            update = { map ->

                // LIMPIAR
                map.overlays.clear()

                // MARCADOR USUARIO
                val userMarker = Marker(map)

                userMarker.position = ubicacionUsuario

                userMarker.title = "Tu ubicación"

                // ICONO DIFERENTE
                userMarker.icon = context.getDrawable(
                    org.osmdroid.library.R.drawable.person
                )

                map.overlays.add(userMarker)

                // PARQUEADEROS FIREBASE
                listaParqueaderos.forEach { parqueadero ->

                    val marker = Marker(map)

                    marker.position = GeoPoint(
                        parqueadero.latitud,
                        parqueadero.longitud
                    )

                    marker.title = parqueadero.nombre

                    marker.subDescription =
                        "${parqueadero.precio} / hora"

                    map.overlays.add(marker)
                }

                // ACTUALIZAR POSICIÓN
                map.controller.animateTo(ubicacionUsuario)

                map.invalidate()
            }
        )

        // TOP BAR
        Row(

            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp),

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

            Text(
                text = "P",
                color = Color(0xFF0B2A73),
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "ParkEasy",
                color = Color(0xFF0B2A73),
                fontSize = 26.sp
            )
        }

        // CARDS INFERIORES
        Column(

            modifier = Modifier.fillMaxSize(),

            verticalArrangement = Arrangement.Bottom
        ) {

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),

                shape = RoundedCornerShape(
                    topStart = 30.dp,
                    topEnd = 30.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Parqueaderos Cercanos",
                        fontSize = 24.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    LazyRow {

                        items(parqueaderosCercanos) { parqueadero ->

                            val distancia = calcularDistancia(

                                ubicacionUsuario.latitude,
                                ubicacionUsuario.longitude,

                                parqueadero.latitud,
                                parqueadero.longitud
                            )

                            Card(

                                modifier = Modifier
                                    .width(260.dp)
                                    .padding(end = 15.dp),

                                shape = RoundedCornerShape(20.dp)
                            ) {

                                Column(

                                    modifier = Modifier
                                        .clickable {

                                            val punto = GeoPoint(

                                                parqueadero.latitud,
                                                parqueadero.longitud
                                            )

                                            // MOVER MAPA
                                            mapView.controller.animateTo(
                                                punto
                                            )

                                            // ZOOM
                                            mapView.controller.setZoom(19.0)
                                        }
                                ) {

                                    // IMAGEN
                                    if (parqueadero.imagenUri.isNotEmpty()) {

                                        Image(

                                            painter =
                                                rememberAsyncImagePainter(
                                                    parqueadero.imagenUri
                                                ),

                                            contentDescription = null,

                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(120.dp)
                                                .clip(
                                                    RoundedCornerShape(
                                                        topStart = 20.dp,
                                                        topEnd = 20.dp
                                                    )
                                                ),

                                            contentScale = ContentScale.Crop
                                        )
                                    }

                                    else {

                                        Box(

                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(120.dp)
                                                .background(Color.Gray),

                                            contentAlignment = Alignment.Center
                                        ) {

                                            Text(
                                                text = "Sin imagen",
                                                color = Color.White
                                            )
                                        }
                                    }

                                    Column(
                                        modifier = Modifier.padding(12.dp)
                                    ) {

                                        Text(
                                            text = parqueadero.nombre,
                                            fontSize = 20.sp
                                        )

                                        Spacer(modifier = Modifier.height(5.dp))

                                        Text(
                                            text = parqueadero.direccion,
                                            color = Color.Gray
                                        )

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {

                                            Icon(
                                                Icons.Default.LocationOn,
                                                contentDescription = null,
                                                tint = Color.Gray
                                            )

                                            Spacer(modifier = Modifier.width(5.dp))

                                            Text(
                                                text = "${distancia.toInt()} m",
                                                color = Color.Gray
                                            )

                                            Spacer(modifier = Modifier.width(12.dp))

                                            Text(
                                                text = "${parqueadero.precio}$ / hora",
                                                color = Color(0xFF00A86B)
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(5.dp))

                                        Text(
                                            text = parqueadero.vehiculo,
                                            color = Color.DarkGray
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// CALCULAR DISTANCIA
fun calcularDistancia(

    lat1: Double,
    lon1: Double,

    lat2: Double,
    lon2: Double

): Double {

    val radioTierra = 6371000.0

    val dLat = Math.toRadians(lat2 - lat1)

    val dLon = Math.toRadians(lon2 - lon1)

    val a = sin(dLat / 2).pow(2.0) +
            cos(Math.toRadians(lat1)) *
            cos(Math.toRadians(lat2)) *
            sin(dLon / 2).pow(2.0)

    val c = 2 * atan2(sqrt(a), sqrt(1 - a))

    return radioTierra * c
}