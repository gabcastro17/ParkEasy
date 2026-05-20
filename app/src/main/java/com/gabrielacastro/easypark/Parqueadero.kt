package com.gabrielacastro.easypark
data class Parqueadero(

    // ID DEL DOCUMENTO FIREBASE
    var id: String = "",

    // NOMBRE
    var nombre: String = "",

    // DIRECCIÓN
    var direccion: String = "",

    // PRECIO
    var precio: String = "",

    // TIPO DE VEHÍCULO
    var vehiculo: String = "",

    // UBICACIÓN
    var latitud: Double = 0.0,

    var longitud: Double = 0.0,

    // IMAGEN
    var imagenUri: String = "",

    // USUARIO QUE CREÓ EL PARQUEADERO
    var usuarioId: String = ""
)