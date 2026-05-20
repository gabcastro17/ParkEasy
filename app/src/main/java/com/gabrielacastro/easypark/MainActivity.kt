package com.gabrielacastro.easypark

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            // GUARDA LA PANTALLA ACTUAL
            var pantallaActual by remember {

                mutableStateOf("home")
            }

            // GUARDA EL PARQUEADERO SELECCIONADO
            var parqueaderoSeleccionado by remember {

                mutableStateOf<Parqueadero?>(null)
            }

            when (pantallaActual) {

                // HOME
                "home" -> HomeScreen(

                    irABuscar = {

                        pantallaActual = "buscar"
                    },

                    irARegistro = {

                        pantallaActual = "register"
                    }
                )

                // REGISTER
                "register" -> RegisterScreen(

                    volverHome = {

                        pantallaActual = "home"
                    },

                    irALogin = {

                        pantallaActual = "login"
                    }
                )

                // LOGIN
                "login" -> LoginScreen(

                    // VOLVER A HOME
                    volverHome = {

                        pantallaActual = "home"
                    },

                    // IR A REGISTER
                    irARegister = {

                        pantallaActual = "register"
                    },

                    // LOGIN EXITOSO
                    irAMisParqueaderos = {

                        pantallaActual = "misParqueaderos"
                    }
                )

                // BUSCAR MAPA
                "buscar" -> BuscarScreen(

                    volver = {

                        pantallaActual = "home"
                    }
                )

                // MIS PARQUEADEROS
                "misParqueaderos" -> MisParqueaderosScreen(

                    irARegistrar = {

                        pantallaActual = "registrarParqueadero"
                    },

                    editarParqueadero = {

                        parqueaderoSeleccionado = it

                        pantallaActual = "editarParqueadero"
                    },

                    irAPerfil = {

                        pantallaActual = "perfil"
                    }
                )

                // REGISTRAR PARQUEADERO
                "registrarParqueadero" -> RegistrarParqueaderoScreen(

                    volver = {

                        pantallaActual = "misParqueaderos"
                    }
                )

                // EDITAR PARQUEADERO
                "editarParqueadero" -> {

                    parqueaderoSeleccionado?.let {

                        EditarParqueaderoScreen(

                            parqueadero = it,

                            volver = {

                                pantallaActual = "misParqueaderos"
                            }
                        )
                    }
                }

                // PERFIL
                "perfil" -> PerfilScreen(

                    volver = {

                        pantallaActual = "misParqueaderos"
                    },

                    cerrarSesion = {

                        pantallaActual = "home"
                    }
                )
            }
        }
    }
}