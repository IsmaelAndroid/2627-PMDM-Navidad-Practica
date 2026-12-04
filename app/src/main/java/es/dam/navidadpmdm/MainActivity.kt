package es.dam.navidadpmdm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.calentamiento.*
import es.dam.navidadpmdm.nivel1.PantallaNivel1
import es.dam.navidadpmdm.nivel2.PantallaNivel2
import es.dam.navidadpmdm.nivel3.PantallaNivel3

/*
 * Menú de la práctica. NO hace falta tocar este fichero.
 *
 *  📘 TEORÍA (examen PMDM, pregunta 20)
 *  R: Una Activity es una PANTALLA de la app con ciclo de vida. Esta es la
 *     MainActivity: la que abre el launcher al pulsar el icono (mira su
 *     <intent-filter> MAIN + LAUNCHER en el AndroidManifest.xml).
 */

private val calentamientos: List<Pair<String, @Composable () -> Unit>> = listOf(
    "C1 · Ciclo de vida de una Activity" to { PantallaC1() },
    "C2 · strings.xml y stringResource" to { PantallaC2() },
    "C3 · AndroidManifest y exported" to { PantallaC3() },
    "C4 · Intent explícito y extras" to { PantallaC4() },
    "C5 · Intent implícito" to { PantallaC5() },
    "C6 · Girar el móvil: rememberSaveable" to { PantallaC6() },
    "C7 · Scaffold" to { PantallaC7() },
    "C8 · LazyColumn y mutableStateListOf" to { PantallaC8() },
    "C9 · Validar: isError y enabled" to { PantallaC9() },
)

private val niveles: List<Pair<String, @Composable () -> Unit>> = listOf(
    "🟢 Nivel 1 · Participantes del amigo invisible" to { PantallaNivel1() },
    "🟡 Nivel 2 · Fichas: Intents y ciclo de vida" to { PantallaNivel2() },
    "🔴 Nivel 3 · Extra: editar con resultado y sortear" to { PantallaNivel3() },
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                AppNavidad()
            }
        }
    }
}

@Composable
fun AppNavidad() {
    var actual by rememberSaveable { mutableIntStateOf(-1) }

    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding()) {
            if (actual == -1) {
                Column(
                    Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text("🎄 PMDM · Práctica de Navidad", style = MaterialTheme.typography.headlineSmall)
                    Text("1) Calentamientos: ejemplos comentados + mini-ejercicios")
                    calentamientos.forEachIndexed { i, (titulo, _) ->
                        OutlinedButton(onClick = { actual = i }, Modifier.fillMaxWidth()) { Text(titulo) }
                    }
                    Text("2) Niveles: haz hasta donde llegues")
                    niveles.forEachIndexed { i, (titulo, _) ->
                        FilledTonalButton(onClick = { actual = calentamientos.size + i }, Modifier.fillMaxWidth()) { Text(titulo) }
                    }
                }
            } else {
                BackHandler { actual = -1 }
                TextButton(onClick = { actual = -1 }) { Text("← Volver al menú") }
                if (actual < calentamientos.size) {
                    Column(Modifier.verticalScroll(rememberScrollState())) {
                        calentamientos[actual].second()
                    }
                } else {
                    // Los niveles usan Scaffold y LazyColumn: ocupan el resto de la pantalla, sin scroll exterior.
                    Box(Modifier.weight(1f)) {
                        niveles[actual - calentamientos.size].second()
                    }
                }
            }
        }
    }
}
