package es.dam.navidadpmdm.comun

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/*
 * Piezas comunes a todas las pantallas. NO hace falta tocar este fichero.
 */

/** Marca un ejercicio que todavía no has hecho. Cuando lo hagas, borra la llamada a Pendiente(...). */
@Composable
fun Pendiente(todo: String) {
    Text(
        "⏳ Falta el TODO $todo",
        color = Color(0xFF8A6D00),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFF4CC), RoundedCornerShape(8.dp))
            .padding(12.dp),
    )
}

/** Un bloque con título dentro de una pantalla (Ejemplo A, Ejercicio C1.1...). */
@Composable
fun Bloque(titulo: String, contenido: @Composable ColumnScope.() -> Unit) {
    OutlinedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(titulo, style = MaterialTheme.typography.titleMedium)
            contenido()
        }
    }
}

/**
 * Registro: escribe en Logcat (filtra por la etiqueta "NAVIDAD") y además guarda
 * la línea para poder verla en la pantalla.
 */
object Registro {
    val lineas = mutableStateListOf<String>()
    fun log(mensaje: String) {
        Log.d("NAVIDAD", mensaje)
        lineas.add(mensaje)
    }
}

/**
 * Lanza un Intent y, si ninguna Activity lo puede atender (por ejemplo, porque
 * no está declarada en el AndroidManifest.xml), avisa con un Toast en vez de cerrar la app.
 */
fun Context.lanzar(intent: Intent) {
    try {
        startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(this, "❌ Nadie puede abrir este Intent. ¿Está declarada la Activity en el Manifest?", Toast.LENGTH_LONG).show()
    }
}
