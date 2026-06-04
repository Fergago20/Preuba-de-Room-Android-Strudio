package ni.edu.uam.pruebaroom.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import ni.edu.uam.pruebaroom.modelo.Equipo
import ni.edu.uam.pruebaroom.ui.components.AppTopBar
import ni.edu.uam.pruebaroom.ui.theme.*
import ni.edu.uam.pruebaroom.viewmodel.EquipoViewModel

@Composable
fun DetailsScreen(
    navController: NavController,
    equipoViewModel: EquipoViewModel
) {
    val equipos by equipoViewModel.equipos.collectAsState()
    var searchText by remember { mutableStateOf("") }
    var equipoAEditar by remember { mutableStateOf<Equipo?>(null) }

    Scaffold(
        topBar = {
            AppTopBar(title = "Inventario de Equipos", onBackClick = { navController.popBackStack() })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundPastel)
                .padding(innerPadding)
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { 
                    searchText = it
                    equipoViewModel.buscar(it)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Buscar por nombre o serie...", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Black) },
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "Equipos encontrados: ${equipos.size}",
                        color = Color.Black,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }

                items(equipos, key = { it.id }) { equipo ->
                    EquipoCard(
                        equipo = equipo,
                        onDelete = { equipoViewModel.eliminar(equipo) },
                        onEdit = { equipoAEditar = equipo }
                    )
                }
                
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }

        // Diálogo de Edición
        equipoAEditar?.let { equipo ->
            EditEquipoDialog(
                equipo = equipo,
                onDismiss = { equipoAEditar = null },
                onConfirm = { updatedEquipo ->
                    equipoViewModel.actualizar(updatedEquipo)
                    equipoAEditar = null
                }
            )
        }
    }
}

@Composable
fun EditEquipoDialog(
    equipo: Equipo,
    onDismiss: () -> Unit,
    onConfirm: (Equipo) -> Unit
) {
    var nombre by remember { mutableStateOf(equipo.nombre) }
    var marca by remember { mutableStateOf(equipo.marca) }
    var serie by remember { mutableStateOf(equipo.numeroSerie) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar Equipo", color = Color.Black, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.Black, unfocusedTextColor = Color.Black)
                )
                OutlinedTextField(
                    value = marca,
                    onValueChange = { marca = it },
                    label = { Text("Marca") },
                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.Black, unfocusedTextColor = Color.Black)
                )
                OutlinedTextField(
                    value = serie,
                    onValueChange = { serie = it },
                    label = { Text("S/N") },
                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.Black, unfocusedTextColor = Color.Black)
                )
            }
        },
        confirmButton = {
            Button(onClick = { 
                onConfirm(equipo.copy(nombre = nombre, marca = marca, numeroSerie = serie))
            }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar", color = Color.Black) }
        },
        containerColor = Color.White
    )
}

@Composable
private fun EquipoCard(
    equipo: Equipo,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    equipo.nombre,
                    color = Color.Black,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar", tint = PrimaryPastel)
                }
            }

            HorizontalDivider(color = Color.LightGray, thickness = 0.5.dp)

            DetailRow(label = "Categoría:", value = equipo.categoria)
            DetailRow(label = "Marca:", value = equipo.marca)
            DetailRow(label = "S/N:", value = equipo.numeroSerie)
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = if (equipo.disponible) "● Disponible" else "○ Prestado",
                    color = if (equipo.disponible) Color(0xFF4CAF50) else Color(0xFFF44336),
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )
                
                TextButton(onClick = onDelete) {
                    Text("Eliminar", color = Color(0xFFF44336))
                }
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.width(85.dp),
            color = Color.Black
        )
        Text(
            value,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
            color = Color.Black
        )
    }
}

private fun Equipo.copy(nombre: String, marca: String, numeroSerie: String): Equipo {
    return Equipo(
        id = this.id,
        nombre = nombre,
        categoria = this.categoria,
        marca = marca,
        numeroSerie = numeroSerie,
        disponible = this.disponible
    )
}
