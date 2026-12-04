package es.dam.navidadpmdm.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.R
import es.dam.navidadpmdm.comun.Bloque
import es.dam.navidadpmdm.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 2 · Recursos: la carpeta res/ y strings.xml
 *  Palabras que vas a usar: res/values/strings.xml, <string name="...">,
 *                           R.string.nombre, stringResource(...), %1$s
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 11)
 *  P: ¿Para qué sirven la carpeta res/, strings.xml y build.gradle.kts?
 *  R: res/: los RECURSOS de la app, todo lo que no es código (imágenes,
 *     iconos, textos, colores…).
 *     strings.xml: guarda los TEXTOS separados del código; se puede traducir la
 *     app cambiando un solo archivo (values-es/strings.xml…).
 *     build.gradle.kts: la receta de construcción (dependencias y versiones).
 */

// ── Ejemplo A (resuelto) · leer un texto de strings.xml ──────────────────
// En app/src/main/res/values/strings.xml hay:
//     <string name="saludo">¡Felices fiestas!</string>
// Android genera la constante R.string.saludo y la leemos con stringResource.
@Composable
private fun EjemploA() {
    Text(stringResource(R.string.saludo))
}

// ── Ejemplo B (resuelto) · un texto con un hueco (%1$s) ──────────────────
//     <string name="hola_nombre">Hola, %1$s. ¡Feliz Navidad!</string>
// %1$s = "aquí va el primer dato, que es un String"
@Composable
private fun EjemploB() {
    var nombre by remember { mutableStateOf("Lucía") }
    OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre") })
    Text(stringResource(R.string.hola_nombre, nombre))
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 11)
//  R: strings.xml guarda los textos de la app separados del código.
//
//  ✏️ TODO C2.1 · Tu primer string
//  1) Abre app/src/main/res/values/strings.xml y añade:
//        <string name="deseo">Este año pido aprobar PMDM</string>
//  2) Aquí, sustituye Pendiente por  Text(stringResource(R.string.deseo))
//  👉 Commit: "C2.1 string deseo"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC2_1() {
    Pendiente("C2.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 11)
//  R: Con los textos en strings.xml, traducir la app es cambiar un solo archivo.
//
//  ✏️ TODO C2.2 · Un string con dos huecos
//  1) Añade a strings.xml:
//        <string name="regalo_para">%1$s le regala a %2$s un %3$s</string>
//  2) Aquí, con stringResource(R.string.regalo_para, a, b, c) muestra:
//        "Ana le regala a Luis un libro"
//  👉 Commit: "C2.2 string con huecos"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC2_2() {
    Pendiente("C2.2")
}

@Composable
fun PantallaC2() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 2 · strings.xml", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · leer un string") { EjemploA() }
        Bloque("Ejemplo B · string con hueco") { EjemploB() }
        Bloque("✏️ C2.1 · Tu primer string") { EjercicioC2_1() }
        Bloque("✏️ C2.2 · String con huecos") { EjercicioC2_2() }
    }
}
