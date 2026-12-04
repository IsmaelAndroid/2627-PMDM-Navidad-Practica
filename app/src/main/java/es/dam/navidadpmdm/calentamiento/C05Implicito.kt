package es.dam.navidadpmdm.calentamiento

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Bloque
import es.dam.navidadpmdm.comun.Pendiente
import es.dam.navidadpmdm.comun.lanzar

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 5 · Intent IMPLÍCITO: pedir algo a otras apps
 *  Palabras que vas a usar: Intent.ACTION_DIAL, ACTION_VIEW, ACTION_SEND,
 *                           Uri.parse("tel:..."), putExtra(Intent.EXTRA_TEXT, ...),
 *                           type = "text/plain", Intent.createChooser
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 40)
 *  P: Diferencia entre Intent explícito e implícito. Ejemplo de cada uno.
 *  R: IMPLÍCITO: solo indica la ACCIÓN que se quiere hacer y es el SISTEMA quien
 *     busca qué app puede hacerla. Ej.: "marcar este número" abre el marcador;
 *     "compartir este texto" muestra las apps para compartir.
 *
 *  📘 TEORÍA (examen PMDM, pregunta 39)
 *  R: Un Intent describe una acción y el sistema se la hace llegar a quien pueda atenderla.
 */

// ── Ejemplo A (resuelto) · llamar por teléfono ───────────────────────────
// ACTION_DIAL abre el marcador con el número escrito (no llama solo: no necesita permiso).
@Composable
private fun EjemploA() {
    val context = LocalContext.current
    Button(onClick = {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:600123456"))
        context.lanzar(intent)
    }) { Text("📞 Llamar a la abuela") }
}

// ── Ejemplo B (resuelto) · abrir una web ─────────────────────────────────
@Composable
private fun EjemploB() {
    val context = LocalContext.current
    Button(onClick = {
        context.lanzar(Intent(Intent.ACTION_VIEW, Uri.parse("https://es.wikipedia.org/wiki/Navidad")))
    }) { Text("🌐 Abrir Wikipedia") }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 40)
//  R: "Compartir este texto" es un Intent implícito: el sistema muestra las apps que pueden hacerlo.
//
//  ✏️ TODO C5.1 · Compartir una felicitación
//  Al pulsar el botón:
//     val intent = Intent(Intent.ACTION_SEND)
//     intent.type = "text/plain"
//     intent.putExtra(Intent.EXTRA_TEXT, felicitacion)
//     context.lanzar(Intent.createChooser(intent, "Enviar felicitación con…"))
//  👉 Commit: "C5.1 compartir felicitación"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC5_1() {
    val context = LocalContext.current
    var felicitacion by remember { mutableStateOf("¡Feliz Navidad y próspero 2027! 🎄") }
    OutlinedTextField(felicitacion, { felicitacion = it }, label = { Text("Felicitación") })
    Pendiente("C5.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 40)
//  R: En el implícito solo digo QUÉ quiero hacer; no digo con qué app.
//
//  ✏️ TODO C5.2 · Llamar al número que escribas
//  Un campo para escribir un teléfono y un botón que abra el marcador con
//  ese número (ACTION_DIAL + Uri.parse("tel:$telefono")).
//  👉 Commit: "C5.2 marcar número"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC5_2() {
    Pendiente("C5.2")
}

@Composable
fun PantallaC5() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 5 · Intent implícito", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · ACTION_DIAL") { EjemploA() }
        Bloque("Ejemplo B · ACTION_VIEW") { EjemploB() }
        Bloque("✏️ C5.1 · Compartir felicitación") { EjercicioC5_1() }
        Bloque("✏️ C5.2 · Marcar un número") { EjercicioC5_2() }
    }
}
