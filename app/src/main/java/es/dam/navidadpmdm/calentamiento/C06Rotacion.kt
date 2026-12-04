package es.dam.navidadpmdm.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Bloque

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 6 · Girar el móvil: la Activity se destruye
 *  Palabras que vas a usar: remember, rememberSaveable, Bundle
 *  ⚠️ Para probarlo, GIRA EL MÓVIL (o el emulador) después de cambiar los valores.
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 21)
 *  P: ¿Qué ocurre con una Activity al girar el móvil? ¿Para qué sirve onSaveInstanceState?
 *  R: Android DESTRUYE la Activity y la vuelve a crear (onDestroy → onCreate).
 *     Lo que estaba en memoria se pierde, aunque esté guardado con remember.
 *     onSaveInstanceState se ejecuta antes de destruirla y guarda los datos en
 *     un BUNDLE (clave → valor) que el sistema devuelve en el siguiente onCreate.
 *     (En Compose, rememberSaveable hace esto por nosotros.)
 *
 *  📘 TEORÍA (examen PMDM, pregunta 22)
 *  P: ¿Qué datos se guardan en el Bundle y cuáles no? ¿Por qué?
 *  R: SÍ: el estado de la interfaz (texto que se escribe, scroll, un contador).
 *     NO: datos grandes (fotos, listados completos) ni los datos "de verdad",
 *     que van a disco o a una base de datos. El Bundle es pequeño (~512 KB).
 */

// ── Ejemplo (resuelto) · remember frente a rememberSaveable ──────────────
@Composable
private fun Ejemplo() {
    var sePierde by remember { mutableStateOf(0) }
    var sobrevive by rememberSaveable { mutableStateOf(0) }
    Button(onClick = { sePierde++; sobrevive++ }) { Text("Sumar a los dos") }
    Text("remember: $sePierde  ← vuelve a 0 al girar")
    Text("rememberSaveable: $sobrevive  ← se guarda en el Bundle")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 21)
//  R: Al girar, la Activity se destruye y lo que está con remember se pierde.
//
//  ✏️ TODO C6.1 · El formulario del amigo invisible se borra al girar
//  Escribe algo, gira el móvil y verás que se pierde. Arréglalo cambiando
//  SOLO lo necesario en las dos líneas de los estados.
//  👉 Commit: "C6.1 sobrevivir al giro"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC6_1() {
    var nombre by remember { mutableStateOf("") }
    var presupuesto by remember { mutableStateOf(20) }
    OutlinedTextField(nombre, { nombre = it }, label = { Text("Tu nombre") })
    Button(onClick = { presupuesto += 5 }) { Text("Presupuesto: $presupuesto € (+5)") }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 22)
//  R: En el Bundle sí va el estado de la interfaz; no los datos grandes.
//
//  ✏️ TODO C6.2 · ¿Bundle sí o no? (contesta en el comentario)
//    a) El texto que el usuario está escribiendo en un campo       → (sí / no y por qué)
//    b) Las 300 fotos del álbum de Navidad                          → (sí / no y por qué)
//    c) La pestaña que el usuario tiene seleccionada                → (sí / no y por qué)
//  👉 Commit: "C6.2 qué va al Bundle"
// ─────────────────────────────────────────────────────────────────────────

@Composable
fun PantallaC6() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 6 · Rotación y Bundle", style = MaterialTheme.typography.headlineSmall)
        Text("Cambia los valores y gira el móvil.")
        Bloque("Ejemplo · remember frente a rememberSaveable") { Ejemplo() }
        Bloque("✏️ C6.1 · El formulario que se borra") { EjercicioC6_1() }
    }
}
