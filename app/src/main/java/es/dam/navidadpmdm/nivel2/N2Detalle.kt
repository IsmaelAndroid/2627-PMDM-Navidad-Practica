@file:OptIn(ExperimentalMaterial3Api::class)

package es.dam.navidadpmdm.nivel2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Pendiente
import es.dam.navidadpmdm.comun.Registro
import es.dam.navidadpmdm.comun.lanzar

/* ═══════════════════════════════════════════════════════════════════════
 *  🟡 NIVEL 2 · Amigo invisible: la ficha de cada participante
 *  Antes: Calentamientos 1, 3, 4 y 5.
 *
 *  Qué tiene que hacer:
 *   - Al tocar un participante de la lista se abre OTRA pantalla
 *     (N2DetalleActivity) con su nombre y su deseo.
 *   - En la ficha hay un botón "Compartir deseo" que abre el menú de
 *     compartir de Android.
 *   - La ficha deja en el Registro (y en Logcat, etiqueta NAVIDAD) los pasos
 *     de su ciclo de vida. Debajo de la lista se ve ese registro.
 *
 *  👉 Haz los TODO EN ORDEN y un COMMIT al terminar cada uno ("N2.1 ...").
 * ═══════════════════════════════════════════════════════════════════════ */

/** Un participante del amigo invisible. (Dado: no hay que tocarlo.) */
data class Participante(val nombre: String, val deseo: String)

private val participantesDeEjemplo = listOf(
    Participante("Ana", "Un libro de dragones"),
    Participante("Luis", "Calcetines con renos"),
    Participante("Marta", "Una taza enorme"),
    Participante("Javi", "Un puzle de 1000 piezas"),
)

@Composable
fun PantallaNivel2() {
    val context = LocalContext.current

    Scaffold(topBar = { TopAppBar(title = { Text("🎁 Fichas del amigo invisible") }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Toca un participante para ver su ficha.")

            LazyColumn(Modifier.weight(1f)) {
                items(participantesDeEjemplo) { p ->
                    ListItem(
                        headlineContent = { Text("🎅 ${p.nombre}") },
                        supportingContent = { Text(p.deseo) },
                        modifier = Modifier.clickable {
                            // ─────────────────────────────────────────────────
                            //  📘 TEORÍA (examen PMDM, pregunta 40)
                            //  P: Diferencia entre Intent explícito e implícito.
                            //  R: El EXPLÍCITO indica EXACTAMENTE qué pantalla se
                            //     abre (normalmente de la propia app). El implícito
                            //     solo indica la acción.
                            //
                            //  ✏️ TODO N2.1 · Abrir la ficha
                            //  Crea un Intent EXPLÍCITO a N2DetalleActivity con dos
                            //  extras: "nombre" → p.nombre y "deseo" → p.deseo.
                            //  Lánzalo con context.lanzar(intent).
                            //  (Hasta que hagas N2.5 saldrá un aviso: ¡es normal!)
                            //  👉 Commit: "N2.1 intent explícito con extras"
                            // ─────────────────────────────────────────────────
                            // escribe aquí el Intent
                        },
                    )
                }
            }

            HorizontalDivider()
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("📜 Registro del ciclo de vida", Modifier.weight(1f), style = MaterialTheme.typography.titleSmall)
                TextButton(onClick = { Registro.lineas.clear() }) { Text("Limpiar") }
            }
            Column(Modifier.height(160.dp)) {
                Registro.lineas.takeLast(8).forEach { Text(it, style = MaterialTheme.typography.bodySmall) }
            }
        }
    }
}

// ═════════════════════════════════════════════════════════════════════════
//  La pantalla de la ficha
// ═════════════════════════════════════════════════════════════════════════

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 20)
//  P: ¿Qué es una Activity y dónde se declara? ¿Qué significa android:exported?
//  R: Una PANTALLA de la app con ciclo de vida. Toda Activity se declara en el
//     AndroidManifest.xml. exported="true": cualquier app puede abrirla;
//     exported="false": solo la propia app. No se expone lo que no hace falta.
//
//  📘 TEORÍA (examen PMDM, pregunta 10)
//  P: ¿Qué es el AndroidManifest.xml?
//  R: El "DNI" de la app: paquete, nombre, icono, las Activities que contiene
//     y los permisos que necesita.
//
//  ✏️ TODO N2.5 · Declara N2DetalleActivity en el AndroidManifest.xml
//  ¿exported true o false? Piénsalo: ¿tiene que abrirla otra app?
//  👉 Commit: "N2.5 declarar la ficha en el Manifest"
// ─────────────────────────────────────────────────────────────────────────
class N2DetalleActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Registro.log("Ficha · onCreate")

        // ─────────────────────────────────────────────────────────────────
        //  📘 TEORÍA (examen PMDM, pregunta 39)
        //  P: ¿Qué es un Intent?
        //  R: Un objeto que DESCRIBE UNA ACCIÓN y puede llevar datos (extras).
        //     La Activity que se abre los lee de `intent`.
        //
        //  ✏️ TODO N2.2 · Lee los extras "nombre" y "deseo"
        //  Si no llegan, usa "?" como valor.
        //  👉 Commit: "N2.2 leer los extras"
        // ─────────────────────────────────────────────────────────────────
        val nombre = "?"   // TODO N2.2
        val deseo = "?"    // TODO N2.2

        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("🎅 $nombre", style = MaterialTheme.typography.headlineMedium)
                    Text("Su deseo: $deseo")

                    // ─────────────────────────────────────────────────────
                    //  📘 TEORÍA (examen PMDM, pregunta 40)
                    //  R: El IMPLÍCITO solo indica la ACCIÓN y el sistema
                    //     busca qué app puede hacerla.
                    //
                    //  ✏️ TODO N2.3 · Botón "Compartir deseo"
                    //  Intent IMPLÍCITO con acción Intent.ACTION_SEND,
                    //  type = "text/plain" y el extra Intent.EXTRA_TEXT con:
                    //      "A $nombre le gustaría: $deseo"
                    //  Lánzalo con lanzar(Intent.createChooser(intent, "Compartir con…"))
                    //  👉 Commit: "N2.3 compartir con ACTION_SEND"
                    // ─────────────────────────────────────────────────────
                    Pendiente("N2.3")

                    OutlinedButton(onClick = { finish() }) { Text("Volver") }
                }
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen PMDM, pregunta 17)
    //  P: Callbacks del ciclo de vida (a) al abrir, (b) al pulsar HOME, (c) al volver.
    //  R: (a) onCreate → onStart → onResume
    //     (b) onPause → onStop
    //     (c) onRestart → onStart → onResume
    //
    //  ✏️ TODO N2.4 · Registra el ciclo de vida de la ficha
    //  Sobrescribe onStart, onResume, onPause, onStop y onDestroy. En cada uno
    //  llama a super y luego a Registro.log("Ficha · onStart") (etc.).
    //  Pruébalo: abre una ficha, pulsa HOME, vuelve, y luego "Volver".
    //  ¿Coincide lo que ves en el registro con la respuesta de arriba?
    //  👉 Commit: "N2.4 logs del ciclo de vida"
    // ─────────────────────────────────────────────────────────────────────
}
