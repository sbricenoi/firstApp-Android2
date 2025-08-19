import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.ExperimentalMaterial3Api 

// Datos de ejemplo
data class Receta(
    val id: Int,
    val nombre: String,
    val ingredientes: List<String>,
    val pasos: List<String>,
    val recomendacionNutricional: String
)

val recetasSemana: List<Receta> = listOf(
    Receta(1, "Ensalada César", listOf("Lechuga", "Pollo", "Queso parmesano"), listOf("Cortar lechuga", "Cocinar pollo"), "Baja en calorías"),
    Receta(2, "Pasta al Pesto", listOf("Pasta", "Pesto", "Queso parmesano"), listOf("Cocinar pasta", "Mezclar con pesto"), "Rica en carbohidratos"),
    Receta(3, "Sopa de Tomate", listOf("Tomate", "Cebolla", "Ajo"), listOf("Cortar tomate", "Cocinar todo"), "Alta en vitaminas"),
    Receta(4, "Tacos de Pollo", listOf("Tortilla", "Pollo", "Salsa"), listOf("Cocinar pollo", "Armar tacos"), "Fuente de proteínas"),
    Receta(5, "Batido de Frutas", listOf("Banana", "Fresa", "Leche"), listOf("Mezclar todo"), "Refrescante y nutritivo")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeeklyMenuScreen() {
    var expanded by remember { mutableStateOf(false) }
    var selectedDay by remember { mutableStateOf(TextFieldValue("Lunes")) }
    val daysOfWeek = listOf("Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo")

    // Asignar recetas a los días de la semana
    val recetasPorDia = daysOfWeek.mapIndexed { index, day ->
        day to recetasSemana[index % recetasSemana.size]
    }.toMap()

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        val screenWidth = maxWidth
        val screenHeight = maxHeight

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Minuta Semanal",
                fontSize = 24.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                TextField(
                    value = selectedDay,
                    onValueChange = { selectedDay = it },
                    label = { Text("Selecciona un día") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expanded
                        )
                    },
                    colors = ExposedDropdownMenuDefaults.textFieldColors(),
                    modifier = Modifier.fillMaxWidth().padding(8.dp)
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    daysOfWeek.forEach { day ->
                        DropdownMenuItem(
                            text = { Text(day) },
                            onClick = {
                                selectedDay = TextFieldValue(day)
                                expanded = false
                            },
                            modifier = Modifier.fillMaxWidth().padding(8.dp)
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(daysOfWeek.size) { index ->
                    val day = daysOfWeek[index]
                    val receta = recetasPorDia[day]
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(text = "$day: ${receta?.nombre}", fontSize = 20.sp)
                            Text(text = "Recomendación: ${receta?.recomendacionNutricional}", fontSize = 16.sp)
                        }
                    }
                }
            }
        }
    }
}
