package es.dam.navidadpmdm.calentamiento

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Bloque
import es.dam.navidadpmdm.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 8 · Listas: LazyColumn y mutableStateListOf
 *  Palabras que vas a usar: LazyColumn, items(...), item { }, mutableStateListOf,
 *                           add, remove, removeAt
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 27)
 *  P: Diferencia entre una lista larga con Column + scroll y con LazyColumn.
 *  R: Column con verticalScroll compone TODOS los elementos de golpe, aunque no
 *     se vean: con miles va lenta y gasta memoria. LazyColumn compone SOLO los
 *     VISIBLES y reutiliza las filas al hacer scroll: la adecuada para listas largas.
 *
 *  📘 TEORÍA (examen PMDM, pregunta 28)
 *  P: ¿Qué es mutableStateListOf y por qué se usa en lugar de una lista normal?
 *  R: Crea una LISTA OBSERVABLE: al añadir o borrar, Compose se entera y
 *     redibuja. Con una lista normal, Compose NO detecta el cambio.
 */

// ── Ejemplo A (resuelto) · LazyColumn con 1000 elementos ─────────────────
@Composable
private fun EjemploA() {
    val numeros = (1..1000).toList()
    // (Altura fija porque esta pantalla ya tiene scroll; en una pantalla normal no hace falta.)
    LazyColumn(Modifier.height(200.dp).border(1.dp, Color.LightGray)) {
        items(numeros) { n -> Text("Copo de nieve nº $n", Modifier.padding(8.dp)) }
    }
}

// ── Ejemplo B (resuelto) · mutableStateListOf ────────────────────────────
@Composable
private fun EjemploB() {
    val canciones = remember { mutableStateListOf("Campana sobre campana") }
    Button(onClick = { canciones.add("Los peces en el río") }) { Text("Añadir villancico") }
    canciones.forEach { Text("🎵 $it") }
}

// ── Ejemplo C (resuelto) · con una lista normal NO se redibuja ───────────
@Composable
private fun EjemploC() {
    val normal = remember { mutableListOf("Uno") }   // ← lista normal
    Button(onClick = { normal.add("Otro") }) { Text("Añadir (no se ve)") }
    Text("Elementos: ${normal.size}  ← no cambia en pantalla")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 27)
//  R: LazyColumn compone solo los elementos visibles: es la opción para listas largas.
//
//  ✏️ TODO C8.1 · El calendario de Adviento
//  Una LazyColumn (Modifier.height(250.dp)) con 24 filas: "Día 1 🍫", "Día 2 🍫"…
//  Pista:  items((1..24).toList()) { dia -> ... }
//  👉 Commit: "C8.1 calendario de Adviento"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC8_1() {
    Pendiente("C8.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 28)
//  R: mutableStateListOf es una lista observable: al añadir o borrar, Compose redibuja.
//
//  ✏️ TODO C8.2 · Los invitados a la cena
//  - Estado `invitados` con remember { mutableStateListOf("Abuela", "Tío Paco") }
//  - Un campo de texto + botón "Añadir" que añade el nombre y vacía el campo
//  - Una fila por invitado con su nombre y un TextButton "Quitar" que lo borra
//    (invitados.remove(nombre))
//  👉 Commit: "C8.2 lista de invitados"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC8_2() {
    Pendiente("C8.2")
}

@Composable
fun PantallaC8() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 8 · LazyColumn y mutableStateListOf", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · LazyColumn con 1000 elementos") { EjemploA() }
        Bloque("Ejemplo B · mutableStateListOf") { EjemploB() }
        Bloque("Ejemplo C · lista normal: no se redibuja") { EjemploC() }
        Bloque("✏️ C8.1 · Calendario de Adviento") { EjercicioC8_1() }
        Bloque("✏️ C8.2 · Invitados a la cena") { EjercicioC8_2() }
    }
}
