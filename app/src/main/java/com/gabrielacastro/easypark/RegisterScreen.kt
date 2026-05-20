package com.gabrielacastro.easypark

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun RegisterScreen(

    volverHome: () -> Unit,

    irALogin: () -> Unit

) {

    val context = LocalContext.current

    val focusManager = LocalFocusManager.current

    // FIREBASE AUTH
    val auth = FirebaseAuth.getInstance()

    // FIRESTORE
    val db = FirebaseFirestore.getInstance()

    // VARIABLES
    var nombre by remember {

        mutableStateOf("")
    }

    var correo by remember {

        mutableStateOf("")
    }

    var password by remember {

        mutableStateOf("")
    }

    var confirmarPassword by remember {

        mutableStateOf("")
    }

    var mostrarPassword by remember {

        mutableStateOf(false)
    }

    var mostrarConfirmarPassword by remember {

        mutableStateOf(false)
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // FLECHA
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
                    contentDescription = null
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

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
            text = "Crear Cuenta",
            fontSize = 28.sp,
            color = Color(0xFF0B2A73)
        )

        Spacer(modifier = Modifier.height(35.dp))

        // NOMBRE
        OutlinedTextField(

            value = nombre,

            onValueChange = {

                nombre = it
            },

            label = {

                Text("Nombre")
            },

            leadingIcon = {

                Icon(
                    Icons.Default.Person,
                    contentDescription = null
                )
            },

            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Next
            ),

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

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

            keyboardOptions = KeyboardOptions(

                keyboardType = KeyboardType.Email,

                imeAction = ImeAction.Next
            ),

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

                        if (mostrarPassword)
                            Icons.Default.VisibilityOff
                        else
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

            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Next
            ),

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // CONFIRMAR PASSWORD
        OutlinedTextField(

            value = confirmarPassword,

            onValueChange = {

                confirmarPassword = it
            },

            label = {

                Text("Confirmar Contraseña")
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

                        mostrarConfirmarPassword =
                            !mostrarConfirmarPassword
                    }

                ) {

                    Icon(

                        if (mostrarConfirmarPassword)
                            Icons.Default.VisibilityOff
                        else
                            Icons.Default.Visibility,

                        contentDescription = null
                    )
                }
            },

            visualTransformation =

                if (mostrarConfirmarPassword)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),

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

        Spacer(modifier = Modifier.height(32.dp))

        // BOTÓN REGISTRO
        Button(

            onClick = {

                // VALIDACIONES
                when {

                    nombre.isEmpty() ||
                            correo.isEmpty() ||
                            password.isEmpty() ||
                            confirmarPassword.isEmpty() -> {

                        Toast.makeText(

                            context,

                            "Completa todos los campos",

                            Toast.LENGTH_SHORT

                        ).show()
                    }

                    !correo.contains("@") ||
                            !correo.contains(".") -> {

                        Toast.makeText(

                            context,

                            "Correo inválido",

                            Toast.LENGTH_SHORT

                        ).show()
                    }

                    password.length < 6 -> {

                        Toast.makeText(

                            context,

                            "La contraseña debe tener mínimo 6 caracteres",

                            Toast.LENGTH_LONG

                        ).show()
                    }

                    password != confirmarPassword -> {

                        Toast.makeText(

                            context,

                            "Las contraseñas no coinciden",

                            Toast.LENGTH_SHORT

                        ).show()
                    }

                    else -> {

                        // CREAR USUARIO
                        auth.createUserWithEmailAndPassword(

                            correo,
                            password

                        ).addOnCompleteListener { task ->

                            if (task.isSuccessful) {

                                val userId =
                                    auth.currentUser?.uid ?: ""

                                val usuario = hashMapOf(

                                    "nombre" to nombre,

                                    "correo" to correo
                                )

                                db.collection("usuarios")

                                    .document(userId)

                                    .set(usuario)

                                    .addOnSuccessListener {

                                        Toast.makeText(

                                            context,

                                            "Cuenta creada",

                                            Toast.LENGTH_SHORT

                                        ).show()

                                        irALogin()
                                    }
                            }

                            else {

                                Toast.makeText(

                                    context,

                                    task.exception?.message
                                        ?: "Error al registrar",

                                    Toast.LENGTH_LONG

                                ).show()
                            }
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

            Text("Crear Cuenta")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // LOGIN
        TextButton(

            onClick = {

                irALogin()
            }
        ) {

            Text(
                text = "¿Ya tienes cuenta? Iniciar Sesión",
                color = Color.DarkGray
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}