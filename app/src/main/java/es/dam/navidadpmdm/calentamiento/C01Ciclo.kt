package es.dam.navidadpmdm.calentamiento

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Bloque
import es.dam.navidadpmdm.comun.Registro
import es.dam.navidadpmdm.comun.lanzar

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 1 · El ciclo de vida de una Activity
 *  Palabras que vas a usar: override, fun onStart(), super.onStart(), Log.d, Logcat
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 16)
 *  P: Explica los tres estados en los que puede estar una aplicación Android.
 *  R: ACTIVA (primer plano): visible y el usuario interactúa.
 *     PAUSADA / en segundo plano: ha perdido el foco; debe guardar su estado,
 *     parar sensores y tareas y reducir el consumo.
 *     DESTRUIDA: el sistema o el usuario la cierra y se liberan sus recursos.
 *
 *  📘 TEORÍA (examen PMDM, pregunta 17)
 *  P: Callbacks del ciclo de vida: (a) al abrir, (b) al pulsar HOME, (c) al volver.
 *  R: (a) onCreate → onStart → onResume
 *     (b) onPause → onStop
 *     (c) onRestart → onStart → onResume
 *
 *  Cómo verlo: abre la Activity y mira la lista de la pantalla o el Logcat
 *  de Android Studio filtrando por la etiqueta  NAVIDAD
 */
class CicloActivity : ComponentActivity() {

    // ── Ejemplo (resuelto): los tres callbacks de "abrir" ────────────────
    // override → sustituimos el método que ya trae ComponentActivity
    // super.onCreate(...) → SIEMPRE se llama primero al método del padre
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Registro.log("onCreate")
        setContent { MaterialTheme { PantallaCiclo() } }
    }

    override fun onStart() {
        super.onStart()
        Registro.log("onStart")
    }

    override fun onResume() {
        super.onResume()
        Registro.log("onResume")
    }

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen PMDM, pregunta 17)
    //  R: Al pulsar HOME: onPause → onStop. Al volver: onRestart → onStart → onResume.
    //
    //  ✏️ TODO C1.1 · Completa el ciclo
    //  Añade, igual que los de arriba, onPause, onStop, onRestart y onDestroy,
    //  cada uno con su Registro.log("...").
    //  Después: abre esta pantalla, pulsa HOME, vuelve a la app y pulsa ATRÁS.
    //  👉 Commit: "C1.1 ciclo de vida completo"
    // ─────────────────────────────────────────────────────────────────────
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 16)
//  R: Pausada = ha perdido el foco; destruida = se cierra y libera recursos.
//
//  ✏️ TODO C1.2 · Contesta en este comentario lo que ves en la lista
//    a) Al GIRAR el móvil con esta pantalla abierta, ¿qué callbacks salen?  → (escribe aquí)
//    b) Al pulsar ATRÁS, ¿cuál es el último callback?                      → (escribe aquí)
//  👉 Commit: "C1.2 observar el ciclo"
// ─────────────────────────────────────────────────────────────────────────

@Composable
private fun PantallaCiclo() {
    Column(Modifier.safeDrawingPadding().padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("Ciclo de vida (gira, pulsa HOME, vuelve…)", style = MaterialTheme.typography.titleLarge)
        OutlinedButton(onClick = { Registro.lineas.clear() }) { Text("Limpiar") }
        Registro.lineas.forEachIndexed { i, l -> Text("${i + 1}. $l") }
    }
}

@Composable
fun PantallaC1() {
    val context = LocalContext.current
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 1 · Ciclo de vida", style = MaterialTheme.typography.headlineSmall)
        Bloque("Abre la Activity y observa los callbacks") {
            Button(onClick = { context.lanzar(Intent(context, CicloActivity::class.java)) }) {
                Text("Abrir CicloActivity")
            }
            Text("Los TODO C1.1 y C1.2 están en el código de CicloActivity.")
        }
    }
}
