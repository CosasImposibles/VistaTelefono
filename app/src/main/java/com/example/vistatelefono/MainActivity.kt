package com.example.vistatelefono

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavegacion()
        }
    }
}

@Composable
fun AppNavegacion() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "bloqueo",
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable(route = "bloqueo") { PantallaBloqueo(onDesbloquear = { navController.navigate("inicio") }) }
        composable(route = "inicio") { PantallaInicio(onCambiarPantalla = { route -> navController.navigate(route) }) }
        composable(route = "inicio2") { PantallaInicio2(onCambiarPantalla = { route -> navController.navigate(route) }) }
        composable(route = "inicio3") { PantallaInicio3(onCambiarPantalla = { route -> navController.navigate(route) }) }
    }
}

@Composable
fun IndicadorPaginas(pantallaActiva: String, onCambiarPantalla: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = { onCambiarPantalla("inicio") },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = if (pantallaActiva == "inicio") Color(0xFF6750A4) else Color.Gray),
            modifier = Modifier
                .padding(horizontal = 5.dp)
                .size(if (pantallaActiva == "inicio") 12.dp else 8.dp)
        ) {}

        Button(
            onClick = { onCambiarPantalla("inicio2") },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = if (pantallaActiva == "inicio2") Color(0xFF6750A4) else Color.Gray),
            modifier = Modifier
                .padding(horizontal = 5.dp)
                .size(if (pantallaActiva == "inicio2") 12.dp else 8.dp)
        ) {}

        Button(
            onClick = { onCambiarPantalla("inicio3") },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = if (pantallaActiva == "inicio3") Color(0xFF6750A4) else Color.Gray),
            modifier = Modifier
                .padding(horizontal = 5.dp)
                .size(if (pantallaActiva == "inicio3") 12.dp else 8.dp)
        ) {}

        Button(
            onClick = { onCambiarPantalla("bloqueo") },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .size(8.dp)
        ) {}
    }
}

@Composable
fun BotonIconoCircular(emoji: String, etiqueta: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(
            onClick = {},
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
            modifier = Modifier.size(76.dp), // Un poco más grande para que respire el icono
            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp) // Quita padding interno
        ) {
            Text(emoji, fontSize = 38.sp, color = Color.White) // Emoji más grande
        }
        Text(etiqueta, fontSize = 12.sp, color = Color.White, modifier = Modifier.padding(top = 6.dp))
    }
}

@Composable
fun BotonImagenCircular(idRes: Int, etiqueta: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(
            onClick = {},
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
            modifier = Modifier.size(76.dp), // Ajustado a 76.dp para coincidir visualmente
            contentPadding = androidx.compose.foundation.layout.PaddingValues(14.dp) // Menos padding = Icono más grande
        ) {
            Image(
                painter = painterResource(id = idRes),
                contentDescription = etiqueta,
                colorFilter = ColorFilter.tint(Color.White), // Forzado a Blanco
                modifier = Modifier.fillMaxSize()
            )
        }
        Text(etiqueta, fontSize = 11.sp, color = Color.White, modifier = Modifier.padding(top = 6.dp))
    }
}

@Composable
fun DockInferior() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1C1C1E))
            .padding(vertical = 16.dp, horizontal = 10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        BotonImagenCircular(R.drawable.ic_camera, "Cámara")
        BotonImagenCircular(R.drawable.ic_huella, "Seguridad")
        BotonImagenCircular(R.drawable.ic_camera, "Fotos")
        BotonImagenCircular(R.drawable.ic_flash, "Minds")
    }
}

@Composable
fun BarraEstado() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 45.dp, bottom = 15.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("9:41", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text("100%", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
    }
}

@Composable
fun WidgetClima() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp)
            .background(Color(0xFF1C1C1E))
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Cupertino", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("Soleado", fontSize = 14.sp, color = Color.Gray)
            }
            Text("24°", fontSize = 42.sp, fontWeight = FontWeight.Light, color = Color.White)
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Máx: 28°", fontSize = 12.sp, color = Color.LightGray)
            Text("Mín: 15°", fontSize = 12.sp, color = Color.LightGray)
            Text("Humedad: 40%", fontSize = 12.sp, color = Color.LightGray)
        }
    }
}

@Composable
fun PantallaBloqueo(onDesbloquear: () -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF3A3A3C)) // Fondo Gris
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        item {
            BarraEstado()
        }

        item {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 15.dp)
            ) {
                Text("Martes, 27 de mayo", fontSize = 20.sp, fontWeight = FontWeight.Medium, color = Color(0xFFE5E5EA))
                Text("10:45", fontSize = 84.sp, fontWeight = FontWeight.Light, color = Color.White)
            }
        }

        item {
            Image(
                painter = painterResource(id = R.drawable.wallpaper),
                contentDescription = "",
                modifier = Modifier.height(280.dp).fillMaxWidth()
            )
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp, bottom = 15.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Botón Cámara de bloqueo (Más grande: 85.dp y menos padding interno)
                Button(
                    onClick = {},
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
                    modifier = Modifier.size(85.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_camera),
                        contentDescription = "",
                        colorFilter = ColorFilter.tint(Color.White),
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Botón Linterna de bloqueo (Más grande: 85.dp y menos padding interno)
                Button(
                    onClick = {},
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
                    modifier = Modifier.size(85.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_flash),
                        contentDescription = "",
                        colorFilter = ColorFilter.tint(Color.White),
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }

        item {
            // Huella digital de desbloqueo: Fondo Transparente e icono Maximizado
            Button(
                onClick = onDesbloquear,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent), // Fondo Transparente pedido
                modifier = Modifier
                    .size(120.dp) // Tamaño del área del botón incrementada
                    .padding(bottom = 16.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp) // Sin márgenes internos para que el icono se vea gigante
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_huella),
                    contentDescription = "Desbloquear con huella",
                    colorFilter = ColorFilter.tint(Color.White), // Blanco
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun PantallaInicio(onCambiarPantalla: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color(0xFF000000)).padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        item { BarraEstado() }
        item { WidgetClima() }
        item {
            Column(
                modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    BotonIconoCircular("⚙️", "Ajustes")
                    BotonIconoCircular("💬", "Mensajes")
                    BotonIconoCircular("🎵", "Música")
                    BotonIconoCircular("🗺️", "Mapas")
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    BotonIconoCircular("📅", "Calendario")
                    BotonIconoCircular("🍿", "Apple TV")
                    BotonIconoCircular("📝", "Notas")
                    BotonIconoCircular("💰", "Bolsa")
                }
            }
        }
        item { DockInferior() }
        item { IndicadorPaginas(pantallaActiva = "inicio", onCambiarPantalla = onCambiarPantalla) }
    }
}

@Composable
fun PantallaInicio2(onCambiarPantalla: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color(0xFF000000)).padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        item { BarraEstado() }
        item { WidgetClima() }
        item {
            Column(
                modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    BotonIconoCircular("✉️", "Correo")
                    BotonIconoCircular("⏰", "Reloj")
                    BotonIconoCircular("🔦", "Linterna")
                    BotonIconoCircular("🎙️", "Notas Voz")
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    BotonIconoCircular("📘", "Libros")
                    BotonIconoCircular("🎨", "Diseño")
                    BotonIconoCircular("📷", "Estudio")
                    BotonIconoCircular("🧩", "Juegos")
                }
            }
        }
        item { DockInferior() }
        item { IndicadorPaginas(pantallaActiva = "inicio2", onCambiarPantalla = onCambiarPantalla) }
    }
}

@Composable
fun PantallaInicio3(onCambiarPantalla: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color(0xFF000000)).padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        item { BarraEstado() }
        item { WidgetClima() }
        item {
            Column(
                modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    BotonIconoCircular("🛒", "Compras")
                    BotonIconoCircular("🍿", "Cine")
                    BotonIconoCircular("🍔", "Comida")
                    BotonIconoCircular("✈️", "Viajes")
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    BotonIconoCircular("💪", "Entrenar")
                    BotonIconoCircular("🎵", "Radio")
                    BotonIconoCircular("🏦", "Banco")
                    BotonIconoCircular("🧊", "Archivos")
                }
            }
        }
        item { DockInferior() }
        item { IndicadorPaginas(pantallaActiva = "inicio3", onCambiarPantalla = onCambiarPantalla) }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    AppNavegacion()
}