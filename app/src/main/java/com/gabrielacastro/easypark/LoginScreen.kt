package com.gabrielacastro.easypark

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun LoginScreen(

    volverHome: () -> Unit,

    irARegister: () -> Unit,

    irAMisParqueaderos: () -> Unit

) {

    // CONTEXTO PARA TOAST
    val context = LocalContext.current

    // FIREBASE AUTH
    val auth = FirebaseAuth.getInstance()

    // VARIABLES
    var correo by remember {

        mutableStateOf("")
    }

    var password by remember {

        mutableStateOf("")
    }

    var mostrarPassword by remember {

        mutableStateOf(false)
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // FLECHA VOLVER
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            IconButton(

                onClick = {

                    volverHome()
                }

            ) {

                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver"
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // LOGO
        Box(
            modifier = Modifier
                .size(70.dp)
                .background(
                    color = Color(0xFF0B2A73),
                    shape = RoundedCornerShape(16.dp)
                ),

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "P",
                color = Color.Green,
                fontSize = 32.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // TITULO
        Text(
            text = "Iniciar Sesión",
            fontSize = 28.sp,
            color = Color(0xFF0B2A73)
        )

        Spacer(modifier = Modifier.height(40.dp))

        // CORREO
        OutlinedTextField(

            value = correo,

            onValueChange = {

                correo = it
            },

            label = {

                Text("Correo Electrónico")
            },

            leadingIcon = {

                Icon(
                    Icons.Default.Email,
                    contentDescription = null
                )
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // PASSWORD
        OutlinedTextField(

            value = password,

            onValueChange = {

                password = it
            },

            label = {

                Text("Contraseña")
            },

            leadingIcon = {

                Icon(
                    Icons.Default.Lock,
                    contentDescription = null
                )
            },

            trailingIcon = {

                IconButton(

                    onClick = {

                        mostrarPassword = !mostrarPassword
                    }

                ) {

                    Icon(
                        Icons.Default.Visibility,
                        contentDescription = null
                    )
                }
            },

            visualTransformation =

                if (mostrarPassword)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // BOTÓN LOGIN
        Button(

            onClick = {

                // VALIDAR CAMPOS
                if (

                    correo.isEmpty() ||
                    password.isEmpty()

                ) {

                    Toast.makeText(

                        context,

                        "Completa todos los campos",

                        Toast.LENGTH_SHORT

                    ).show()
                }

                // LOGIN FIREBASE
                else {

                    auth.signInWithEmailAndPassword(

                        correo,
                        password

                    ).addOnCompleteListener { task ->

                        // LOGIN EXITOSO
                        if (task.isSuccessful) {

                            Toast.makeText(

                                context,

                                "Bienvenido",

                                Toast.LENGTH_SHORT

                            ).show()

                            // IR A MIS PARQUEADEROS
                            irAMisParqueaderos()
                        }

                        // ERROR
                        else {

                            Toast.makeText(

                                context,

                                task.exception?.message
                                    ?: "Error al iniciar sesión",

                                Toast.LENGTH_LONG

                            ).show()
                        }
                    }
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0B2A73)
            ),

            shape = RoundedCornerShape(12.dp)
        ) {

            Text("Iniciar Sesión")
        }

        Spacer(modifier = Modifier.height(30.dp))

        // IR A REGISTER
        TextButton(

            onClick = {

                irARegister()
            }
        ) {

            Text(
                text = "¿No tienes cuenta? Crear Cuenta",
                color = Color.DarkGray
            )
        }
    }
}