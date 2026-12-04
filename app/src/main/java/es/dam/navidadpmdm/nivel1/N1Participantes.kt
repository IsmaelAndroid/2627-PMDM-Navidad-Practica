@file:OptIn(ExperimentalMaterial3Api::class)

package es.dam.navidadpmdm.nivel1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  🟢 NIVEL 1 · Amigo invisible: la lista de participantes   (apartado 2.3)
 *  Antes: Calentamientos 7, 8 y 9.
 *
 *  Qué tiene que hacer la pantalla:
 *   - Un campo para escribir un nombre, en rojo si ya está en la lista o tiene
 *     menos de 2 letras, y un botón "Añadir" que solo funciona si es válido.
 *   - Una LazyColumn con los participantes y un botón "Quitar" en cada uno.
 *   - En la barra superior, cuántos participantes hay.
 *
 *  👉 Haz los TODO EN ORDEN y un COMMIT al terminar cada uno ("N1.1 ...").
 * ═══════════════════════════════════════════════════════════════════════ */

@Composable
fun PantallaNivel1() {

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen PMDM, pregunta 28)
    //  P: ¿Qué es mutableStateListOf y por qué se usa en lugar de una lista normal?
    //  R: Crea una lista OBSERVABLE: al añadir o borrar, Compose se entera y
    //     redibuja. Con una lista normal no detecta el cambio.
    //
    //  ✏️ TODO N1.1 · Los estados
    //    - `participantes` = remember { mutableStateListOf("Ana", "Luis") }
    //    - `nombre` = el texto que se escribe (String, empieza en "")
    //  👉 Commit: "N1.1 estados"
    // ─────────────────────────────────────────────────────────────────────
    // escribe aquí los dos estados

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen PMDM, pregunta 26)
    //  P: ¿Qué es un Scaffold? Partes principales.
    //  R: La estructura estándar de una pantalla: topBar, contenido y
    //     floatingActionButton. El contenido recibe un PaddingValues que hay que aplicar.
    //
    //  ✏️ TODO N1.5 (hazlo al final) · El título con el número de participantes
    //  Cambia el título de la TopAppBar por:  "🎁 Amigo invisible (X)"
    //  donde X es participantes.size
    //  👉 Commit: "N1.5 título con contador"
    // ─────────────────────────────────────────────────────────────────────
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("🎁 Amigo invisible") })
        },
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen PMDM, pregunta 29)
            //  P: ¿Para qué sirven isError en el campo y enabled en el botón?
            //  R: isError marca el campo EN ROJO cuando el valor no es válido (dice
            //     DÓNDE está el fallo). enabled desactiva el botón mientras los datos
            //     no son válidos. "El campo informa y el botón decide."
            //
            //  ✏️ TODO N1.2 · El campo con validación
            //  Calcula:  val repetido = participantes.contains(nombre.trim())
            //            val valido = nombre.trim().length >= 2 && !repetido
            //  y pinta un OutlinedTextField con label "Nombre",
            //  isError = nombre.isNotEmpty() && !valido   y un supportingText que diga
            //  "Ya está en la lista" o "Mínimo 2 letras" según el caso.
            //  👉 Commit: "N1.2 campo con validación"
            //
            //  ✏️ TODO N1.3 · El botón Añadir
            //  Button "Añadir", enabled = valido. Al pulsar: participantes.add(nombre.trim())
            //  y nombre = "".
            //  👉 Commit: "N1.3 botón añadir"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N1.2 y N1.3")

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen PMDM, pregunta 27)
            //  P: Diferencia entre Column con scroll y LazyColumn.
            //  R: Column compone todos los elementos de golpe; LazyColumn solo los
            //     visibles y reutiliza las filas: la adecuada para listas largas.
            //
            //  ✏️ TODO N1.4 · La lista
            //  Una LazyColumn (Modifier.weight(1f)) con items(participantes):
            //  cada fila es una Row con el nombre (Modifier.weight(1f)) y un
            //  TextButton "Quitar" que hace participantes.remove(nombre).
            //  👉 Commit: "N1.4 LazyColumn de participantes"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N1.4")
        }
    }
}
