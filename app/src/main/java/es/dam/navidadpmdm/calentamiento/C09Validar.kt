package es.dam.navidadpmdm.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import es.dam.navidadpmdm.comun.Bloque
import es.dam.navidadpmdm.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 9 · Validar un formulario: isError y enabled
 *  Palabras que vas a usar: isError, supportingText, enabled, toIntOrNull,
 *                           all { it.isDigit() }, KeyboardOptions
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen PMDM, pregunta 29)
 *  P: En un formulario con Compose, ¿para qué sirven isError y enabled?
 *  R: isError marca el campo EN ROJO cuando su valor no es válido: indica DÓNDE
 *     está el fallo. enabled DESACTIVA el botón mientras los datos no son
 *     válidos: no se puede guardar un formulario incorrecto.
 *     "El campo informa y el botón decide."
 */

// ── Ejemplo (resuelto) ───────────────────────────────────────────────────
@Composable
private fun Ejemplo() {
    var edad by remember { mutableStateOf("") }
    val edadOk = edad.toIntOrNull() != null      // ¿se puede convertir en número?
    OutlinedTextField(
        value = edad,
        onValueChange = { edad = it },
        label = { Text("Edad") },
        isError = edad.isNotEmpty() && !edadOk,                   // rojo solo si hay algo mal escrito
        supportingText = { if (edad.isNotEmpty() && !edadOk) Text("Escribe solo números") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    )
    Button(onClick = { }, enabled = edadOk) { Text("Guardar") }    // el botón decide
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen PMDM, pregunta 29)
//  R: isError marca en rojo el campo inválido; enabled desactiva el botón hasta que todo es válido.
//
//  ✏️ TODO C9.1 · Inscripción a la carrera de San Silvestre
//  Dos campos:
//    - nombre: error si tiene MENOS de 3 letras (y no está vacío)
//    - teléfono: error si no son exactamente 9 dígitos (y no está vacío)
//      pista: tel.length == 9 && tel.all { it.isDigit() }
//  Cada campo con isError y un supportingText que explique el error.
//  Un botón "Inscribirme" que solo esté activo si LOS DOS son válidos.
//  Al pulsarlo, muestra "✅ Inscrito: <nombre>".
//  👉 Commit: "C9.1 formulario San Silvestre"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC9_1() {
    Pendiente("C9.1")
}

@Composable
fun PantallaC9() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 9 · isError y enabled", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo · validar la edad") { Ejemplo() }
        Bloque("✏️ C9.1 · San Silvestre") { EjercicioC9_1() }
    }
}
