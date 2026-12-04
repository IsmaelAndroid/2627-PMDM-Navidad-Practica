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
import es.dam.navidadpmdm.comun.lanzar

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 3 · AndroidManifest.xml y Activities
 *  Palabras que vas a usar: <activity android:name="..." android:exported="..."/>
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 10)
 *  P: ¿Qué es el AndroidManifest.xml y qué información declara?
 *  R: Es el "DNI" de la app: sin él, Android no sabe que la app existe. Declara
 *     el paquete, el nombre y el icono, las ACTIVITIES que contiene (y cuál se
 *     abre al pulsar el icono) y los PERMISOS que necesita.
 *
 *  📘 TEORÍA (examen PMDM, pregunta 20)
 *  P: ¿Qué es una Activity y dónde se declara? ¿Qué significa android:exported?
 *  R: Una PANTALLA de la app con ciclo de vida. Toda Activity se declara en el
 *     AndroidManifest.xml. exported="true": cualquier app puede abrirla;
 *     "false": solo la propia app. Es una medida de seguridad.
 */

// ── Ejemplo (resuelto) · una Activity ya declarada ───────────────────────
// Mira en app/src/main/AndroidManifest.xml la línea:
//    <activity android:name=".calentamiento.CicloActivity" android:exported="false" />
// Por eso el botón del Calentamiento 1 funciona.

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 20)
//  R: Toda Activity se declara en el AndroidManifest.xml.
//
//  ✏️ TODO C3.1 · Declara la Activity BelenActivity
//  La clase BelenActivity ya está escrita (abajo), pero el botón de la pantalla
//  dice "Nadie puede abrir este Intent". Declárala en el AndroidManifest.xml,
//  dentro de <application>, con exported="false". Vuelve a probar el botón.
//  👉 Commit: "C3.1 declarar BelenActivity"
// ─────────────────────────────────────────────────────────────────────────
class BelenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().padding(24.dp)) {
                    Text("🐑🐂🫏  ⭐  👶  🐫🐫🐫", style = MaterialTheme.typography.headlineMedium)
                    Text("¡Has declarado bien la Activity!")
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 20)
//  R: exported="true" → cualquier app puede abrirla; "false" → solo la propia app.
//
//  ✏️ TODO C3.2 · Contesta en este comentario
//    a) ¿Por qué la MainActivity tiene exported="true" y BelenActivity "false"?  → (escribe aquí)
//    b) ¿Qué <intent-filter> lleva la MainActivity y para qué sirve?            → (escribe aquí)
//  👉 Commit: "C3.2 exported e intent-filter"
// ─────────────────────────────────────────────────────────────────────────

@Composable
fun PantallaC3() {
    val context = LocalContext.current
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 3 · El Manifest", style = MaterialTheme.typography.headlineSmall)
        Bloque("✏️ C3.1 · Abrir BelenActivity") {
            Button(onClick = { context.lanzar(Intent(context, BelenActivity::class.java)) }) {
                Text("Abrir el belén")
            }
            Text("Si sale «Nadie puede abrir este Intent», te falta declararla.")
        }
    }
}
