@file:OptIn(ExperimentalMaterial3Api::class)

package es.dam.navidadpmdm.nivel3

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Pendiente
import es.dam.navidadpmdm.comun.lanzar
import es.dam.navidadpmdm.nivel2.Participante

/* ═══════════════════════════════════════════════════════════════════════
 *  🔴 NIVEL 3 (extra) · Amigo invisible: editar deseos y hacer el sorteo
 *  Antes: Calentamiento 6 y los niveles 1 y 2.
 *
 *  Qué tiene que hacer:
 *   - La lista de participantes NO se pierde al girar el móvil.
 *   - "Editar" abre otra pantalla (N3EditarActivity) donde se cambia el deseo,
 *     y al "Guardar" el deseo nuevo VUELVE a esta pantalla (un resultado).
 *   - "🎲 Sortear" reparte el amigo invisible (nadie se regala a sí mismo) y abre
 *     N3ResultadoActivity con el reparto; desde allí se puede compartir.
 *
 *  👉 Haz los TODO EN ORDEN y un COMMIT al terminar cada uno ("N3.1 ...").
 * ═══════════════════════════════════════════════════════════════════════ */

/**
 * Reparte el amigo invisible: devuelve líneas "Ana → Luis".
 * Baraja hasta que nadie se toca a sí mismo. (Dada: no hay que tocarla.)
 */
fun sortear(nombres: List<String>): ArrayList<String> {
    require(nombres.size >= 2)
    var destino: List<String>
    do {
        destino = nombres.shuffled()
    } while (nombres.indices.any { nombres[it] == destino[it] })
    return ArrayList(nombres.indices.map { "${nombres[it]} → ${destino[it]}" })
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 22)
//  P: ¿Qué datos se guardan en el Bundle y cuáles no?
//  R: SÍ el estado de la interfaz (pequeño). NO los datos grandes. En el Bundle
//     solo caben tipos sencillos (String, Int, listas de ellos...), así que una
//     lista de objetos hay que CONVERTIRLA a algo sencillo para guardarla.
//
//  ✏️ TODO N3.1 · Un Saver para la lista de participantes
//  Completa ParticipantesSaver con listSaver:
//    save    → convierte la lista en una List<String> intercalando
//              nombre, deseo, nombre, deseo...   (pista: flatMap { listOf(it.nombre, it.deseo) })
//    restore → hace lo contrario: chunked(2) y crea un Participante con cada pareja,
//              y lo mete en un mutableStateListOf (pista: .toMutableStateList()).
//  👉 Commit: "N3.1 Saver de la lista"
// ─────────────────────────────────────────────────────────────────────────
val ParticipantesSaver = listSaver<SnapshotStateList<Participante>, String>(
    save = { lista -> emptyList() },                 // TODO N3.1
    restore = { planos -> mutableStateListOf() },    // TODO N3.1
)

@Composable
fun PantallaNivel3() {
    val context = LocalContext.current

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen PMDM, pregunta 21)
    //  P: ¿Qué ocurre con una Activity al girar el móvil?
    //  R: Android la DESTRUYE y la vuelve a crear: lo guardado con remember se
    //     pierde. rememberSaveable guarda el estado en el Bundle.
    //
    //  ✏️ TODO N3.2 · La lista sobrevive al giro
    //  Cambia remember por rememberSaveable(saver = ParticipantesSaver).
    //  Pruébalo: edita un deseo, gira el móvil y comprueba que sigue ahí.
    //  👉 Commit: "N3.2 lista con rememberSaveable"
    // ─────────────────────────────────────────────────────────────────────
    val participantes = remember {
        mutableStateListOf(
            Participante("Ana", "Un libro de dragones"),
            Participante("Luis", "Calcetines con renos"),
            Participante("Marta", "Una taza enorme"),
        )
    }

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen PMDM, pregunta 38)
    //  P: ¿Cómo elige una app una foto de la galería con un Intent?
    //  R: Se lanza con un ActivityResultContracts (GetContent) y la app
    //     RECIBE UN RESULTADO cuando el usuario termina.
    //     Aquí es lo mismo, pero con una pantalla nuestra:
    //     ActivityResultContracts.StartActivityForResult().
    //
    //  ✏️ TODO N3.3 · El lanzador que recibe el deseo editado
    //  val editar = rememberLauncherForActivityResult(
    //      ActivityResultContracts.StartActivityForResult()) { resultado -> ... }
    //  Dentro: si resultado.resultCode == Activity.RESULT_OK, lee del
    //  resultado.data los extras "indice" (Int, -1 por defecto) y "deseo" (String)
    //  y cambia ese participante:  participantes[i] = participantes[i].copy(deseo = d)
    //  👉 Commit: "N3.3 recibir el resultado"
    // ─────────────────────────────────────────────────────────────────────

    Scaffold(
        topBar = { TopAppBar(title = { Text("🎲 Sorteo del amigo invisible") }) },
        floatingActionButton = {
            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen PMDM, pregunta 39)
            //  R: Un Intent describe una acción y puede llevar datos (extras).
            //
            //  ✏️ TODO N3.5 · Sortear
            //  El FAB "🎲 Sortear" abre N3ResultadoActivity con el extra
            //  "reparto" → sortear(participantes.map { it.nombre })
            //  Como es una lista de String usa intent.putStringArrayListExtra(...)
            //  👉 Commit: "N3.5 sortear y abrir el resultado"
            // ─────────────────────────────────────────────────────────────
            ExtendedFloatingActionButton(onClick = {
                // TODO N3.5
            }) { Text("🎲 Sortear") }
        },
    ) { padding ->
        LazyColumn(Modifier.padding(padding).padding(16.dp)) {
            itemsIndexed(participantes) { i, p ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("🎅 ${p.nombre}", style = MaterialTheme.typography.titleMedium)
                        Text(p.deseo)
                    }
                    TextButton(onClick = {
                        // ─────────────────────────────────────────────────
                        //  ✏️ TODO N3.4 · Abrir el editor
                        //  Intent a N3EditarActivity con los extras "indice" → i
                        //  y "deseo" → p.deseo, y lánzalo con editar.launch(intent)
                        //  (¡NO con lanzar!: así esperamos su resultado).
                        //  👉 Commit: "N3.4 abrir el editor esperando resultado"
                        // ─────────────────────────────────────────────────
                        // TODO N3.4
                    }) { Text("Editar") }
                }
                HorizontalDivider()
            }
        }
    }
}

// ═════════════════════════════════════════════════════════════════════════
//  Pantalla para editar el deseo
// ═════════════════════════════════════════════════════════════════════════
class N3EditarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val indice = intent.getIntExtra("indice", -1)
        val deseoInicial = intent.getStringExtra("deseo") ?: ""
        setContent {
            MaterialTheme {
                var deseo by rememberSaveable { mutableStateOf(deseoInicial) }
                Column(Modifier.safeDrawingPadding().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("✏️ Editar deseo", style = MaterialTheme.typography.headlineMedium)
                    OutlinedTextField(deseo, { deseo = it }, label = { Text("Deseo") }, modifier = Modifier.fillMaxWidth())

                    // ─────────────────────────────────────────────────────
                    //  ✏️ TODO N3.6 · Devolver el resultado
                    //  Al pulsar "Guardar": crea un Intent() VACÍO con los extras
                    //  "indice" → indice y "deseo" → deseo,
                    //  llama a setResult(Activity.RESULT_OK, eseIntent) y a finish().
                    //  👉 Commit: "N3.6 devolver el deseo con setResult"
                    // ─────────────────────────────────────────────────────
                    Button(onClick = {
                        finish()
                    }, enabled = deseo.isNotBlank()) { Text("Guardar") }
                    OutlinedButton(onClick = { finish() }) { Text("Cancelar") }
                }
            }
        }
    }
}

// ═════════════════════════════════════════════════════════════════════════
//  Pantalla con el resultado del sorteo
// ═════════════════════════════════════════════════════════════════════════
class N3ResultadoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ─────────────────────────────────────────────────────────────────
        //  ✏️ TODO N3.7 · Leer el reparto y compartirlo
        //  - reparto = intent.getStringArrayListExtra("reparto") ?: arrayListOf()
        //  - El botón "Compartir" manda TODO el reparto (una línea por pareja:
        //    reparto.joinToString("\n")) con ACTION_SEND + createChooser.
        //  👉 Commit: "N3.7 leer y compartir el reparto"
        // ─────────────────────────────────────────────────────────────────
        val reparto = arrayListOf<String>()   // TODO N3.7
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("🎲 Reparto", style = MaterialTheme.typography.headlineMedium)
                    reparto.forEach { Text("🎁 $it") }
                    Pendiente("N3.7")
                    OutlinedButton(onClick = { finish() }) { Text("Volver") }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 20)
//  R: Toda Activity se declara en el AndroidManifest.xml; exported="false" si
//     solo la abre la propia app.
//
//  ✏️ TODO N3.8 · Declara N3EditarActivity y N3ResultadoActivity en el Manifest
//  👉 Commit: "N3.8 declarar las Activities en el Manifest"
//  (Sin esto, N3.4 y N3.5 no abren nada: haz este TODO en cuanto llegues a N3.4.)
// ─────────────────────────────────────────────────────────────────────────
