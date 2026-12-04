package es.dam.navidadpmdm.calentamiento

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
 *  CALENTAMIENTO 4 · Intent EXPLÍCITO y extras
 *  Palabras que vas a usar: Intent(context, Destino::class.java), putExtra,
 *                           intent.getStringExtra, intent.getIntExtra, finish()
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 39)
 *  P: ¿Qué es un Intent? Pon dos ejemplos.
 *  R: Un objeto que DESCRIBE UNA ACCIÓN que se quiere realizar y que el sistema
 *     hace llegar a quien pueda atenderla. Ej.: abrir otra pantalla de la app;
 *     pedir una acción a otra app (marcar un número, compartir un texto).
 *
 *  📘 TEORÍA (examen PMDM, pregunta 40)
 *  P: Diferencia entre Intent explícito e implícito.
 *  R: EXPLÍCITO: indica EXACTAMENTE qué pantalla se abre (normalmente de la propia app).
 *     IMPLÍCITO: solo indica la ACCIÓN y el sistema busca qué app puede hacerla.
 */

// ── Ejemplo (resuelto) · abrir una pantalla pasándole un dato ─────────────
// Intent(context, X::class.java) → "quiero abrir X" (explícito: digo cuál)
// putExtra("clave", valor)       → le meto un dato en la "mochila" del Intent
class PostalActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Leemos el extra con la MISMA clave. Si no llega, usamos un valor por defecto.
        val para = intent.getStringExtra("para") ?: "alguien"
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("💌 Postal para $para", style = MaterialTheme.typography.headlineMedium)
                    // finish() cierra esta Activity y volvemos a la anterior
                    Button(onClick = { finish() }) { Text("Volver") }
                }
            }
        }
    }
}

@Composable
private fun Ejemplo() {
    val context = LocalContext.current
    var para by remember { mutableStateOf("Abuela") }
    OutlinedTextField(para, { para = it }, label = { Text("Para") })
    Button(onClick = {
        val intent = Intent(context, PostalActivity::class.java)
        intent.putExtra("para", para)
        context.lanzar(intent)
    }) { Text("Enviar postal") }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 40)
//  R: Intent explícito: indica exactamente qué pantalla se quiere abrir.
//
//  ✏️ TODO C4.1 · Abrir la ficha de un Rey Mago
//  Al pulsar el botón, abre FichaReyActivity con DOS extras:
//     "rey"  → el texto del campo (String)
//     "cartas" → el número de cartas (Int)
//  👉 Commit: "C4.1 intent con dos extras"
//
//  ✏️ TODO C4.2 · Leer los extras en FichaReyActivity (más abajo)
//  👉 Commit: "C4.2 leer extras"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC4_1() {
    val context = LocalContext.current
    var rey by remember { mutableStateOf("Melchor") }
    var cartas by remember { mutableStateOf(3) }
    OutlinedTextField(rey, { rey = it }, label = { Text("Rey Mago") })
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { cartas++ }) { Text("Cartas: $cartas (+1)") }
    }
    Pendiente("C4.1")
}

class FichaReyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ─────────────────────────────────────────────────────────────────
        //  📘 TEORÍA (examen PMDM, pregunta 39)
        //  R: El Intent lleva los datos; la Activity que se abre los lee de `intent`.
        //
        //  ✏️ TODO C4.2 · Lee los extras
        //  rey    = intent.getStringExtra("rey") ?: "?"
        //  cartas = intent.getIntExtra("cartas", 0)     ← el 0 es el valor si no llega
        // ─────────────────────────────────────────────────────────────────
        val rey = "?"     // TODO C4.2
        val cartas = 0    // TODO C4.2
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("👑 $rey", style = MaterialTheme.typography.headlineMedium)
                    Text("Ha recibido $cartas cartas")
                    Button(onClick = { finish() }) { Text("Volver") }
                }
            }
        }
    }
}

@Composable
fun PantallaC4() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 4 · Intent explícito", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo · postal con un extra") { Ejemplo() }
        Bloque("✏️ C4.1 y C4.2 · Ficha de un Rey Mago") { EjercicioC4_1() }
    }
}
