@file:OptIn(ExperimentalMaterial3Api::class)

package es.dam.navidadpmdm.calentamiento

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Bloque
import es.dam.navidadpmdm.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 7 · Scaffold: el andamio de una pantalla
 *  Palabras que vas a usar: Scaffold, topBar, TopAppBar, floatingActionButton,
 *                           FloatingActionButton, PaddingValues (padding ->)
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 26)
 *  P: ¿Qué es un Scaffold? Nombra sus partes principales.
 *  R: La ESTRUCTURA ESTÁNDAR de una pantalla en Material 3. Partes:
 *     topBar (barra superior con el título), el CONTENIDO (centro) y
 *     floatingActionButton (el botón flotante, FAB).
 *     El contenido recibe un PaddingValues con el espacio que ocupan la barra
 *     y el FAB, y hay que APLICARLO para que nada quede tapado.
 */

// ── Ejemplo (resuelto) ───────────────────────────────────────────────────
@Composable
private fun Ejemplo() {
    // (El Box con altura fija es solo para poder meter un Scaffold dentro de esta pantalla.)
    Box(Modifier.height(260.dp).border(1.dp, Color.LightGray)) {
        Scaffold(
            topBar = { TopAppBar(title = { Text("🎅 Mi pantalla") }) },            // 1) barra superior
        ) { padding ->                                                             // 2) el PaddingValues
            Column(Modifier.padding(padding).padding(16.dp)) {                     // 3) ¡se aplica!
                Text("Este texto no queda debajo de la barra porque usa el padding del Scaffold.")
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 26)
//  R: topBar, contenido y floatingActionButton; el contenido aplica el PaddingValues.
//
//  ✏️ TODO C7.1 · Un Scaffold con botón flotante
//  Dentro del Box, un Scaffold con:
//    - topBar: TopAppBar con el título "🍪 Galletas"
//    - floatingActionButton: FloatingActionButton(onClick = { galletas++ })
//        { Text("+") }
//    - contenido: Column con Modifier.padding(padding) y un Text "Galletas: X"
//  👉 Commit: "C7.1 Scaffold con FAB"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC7_1() {
    var galletas by remember { mutableStateOf(0) }
    Box(Modifier.height(260.dp).border(1.dp, Color.LightGray)) {
        Pendiente("C7.1")
    }
}

@Composable
fun PantallaC7() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 7 · Scaffold", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo · Scaffold con topBar") { Ejemplo() }
        Bloque("✏️ C7.1 · Scaffold con FAB") { EjercicioC7_1() }
    }
}
