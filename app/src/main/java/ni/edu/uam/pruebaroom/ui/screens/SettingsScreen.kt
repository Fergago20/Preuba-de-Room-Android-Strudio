package ni.edu.uam.pruebaroom.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch
import ni.edu.uam.pruebaroom.modelo.Prestamo
import ni.edu.uam.pruebaroom.modelo.PrestamoConEquipo
import ni.edu.uam.pruebaroom.ui.components.AppTopBar
import ni.edu.uam.pruebaroom.ui.theme.*
import ni.edu.uam.pruebaroom.viewmodel.EquipoViewModel
import ni.edu.uam.pruebaroom.viewmodel.PrestamoViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun SettingsScreen(
    navController: NavController,
    equipoViewModel: EquipoViewModel,
    prestamoViewModel: PrestamoViewModel
) {
    val equipos by equipoViewModel.equipos.collectAsState()
    val prestamosConEquipo by prestamoViewModel.prestamosConEquipo.collectAsState()
    val scope = rememberCoroutineScope()

    var equipoId by remember { mutableStateOf("") }
    var solicitante by remember { mutableStateOf("") }
    var fechaPrestamo by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var successMsg by remember { mutableStateOf<String?>(null) }
    var searchLoanText by remember { mutableStateOf("") }
    var prestamoAEditar by remember { mutableStateOf<Prestamo?>(null) }

    // Filtrar solo los préstamos activos (sin fecha de devolución)
    val prestamosActivos = prestamosConEquipo.filter { it.prestamo.fechaDevolucion == null }

    Scaffold(
        topBar = {
            AppTopBar(title = "Gestión de Préstamos", onBackClick = { navController.popBackStack() })
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundPastel)
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Nuevo Préstamo",
                    color = Color.Black,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                )
            }

            item {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Equipos disponibles",
                            style = MaterialTheme.typography.labelLarge,
                            color = PrimaryPastel
                        )
                        val disponibles = equipos.filter { it.disponible }
                        if (disponibles.isEmpty()) {
                            Text("No hay equipos disponibles actualmente", color = Color.Gray)
                        } else {
                            Text(
                                text = disponibles.joinToString { "#${it.id} ${it.nombre}" },
                                color = Color.Black,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        OutlinedTextField(
                            value = equipoId,
                            onValueChange = { equipoId = it },
                            label = { Text("ID de equipo", color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            leadingIcon = { Icon(Icons.Default.Info, contentDescription = null, tint = Color.Black) },
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedLabelColor = Color.Black,
                                unfocusedLabelColor = Color.DarkGray
                            )
                        )

                        OutlinedTextField(
                            value = solicitante,
                            onValueChange = { solicitante = it },
                            label = { Text("Nombre del Solicitante", color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color.Black) },
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedLabelColor = Color.Black,
                                unfocusedLabelColor = Color.DarkGray
                            )
                        )

                        OutlinedTextField(
                            value = fechaPrestamo,
                            onValueChange = { fechaPrestamo = it },
                            label = { Text("Fecha Préstamo (AAAA-MM-DD)", color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null, tint = Color.Black) },
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedLabelColor = Color.Black,
                                unfocusedLabelColor = Color.DarkGray
                            )
                        )

                        if (errorMsg != null) {
                            Text(text = errorMsg!!, color = Color.Red, style = MaterialTheme.typography.bodySmall)
                        }
                        if (successMsg != null) {
                            Text(text = successMsg!!, color = Color(0xFF4CAF50), style = MaterialTheme.typography.bodySmall)
                        }

                        Button(
                            onClick = {
                                val idInt = equipoId.toIntOrNull()
                                if (idInt == null || solicitante.isBlank() || fechaPrestamo.isBlank()) {
                                    errorMsg = "Por favor, completa los campos obligatorios."
                                    successMsg = null
                                } else {
                                    scope.launch {
                                        try {
                                            prestamoViewModel.registrarPrestamo(
                                                Prestamo(
                                                    equipoId = idInt,
                                                    solicitante = solicitante,
                                                    fechaPrestamo = fechaPrestamo,
                                                    fechaDevolucion = null
                                                )
                                            )
                                            successMsg = "¡Préstamo registrado con éxito!"
                                            errorMsg = null
                                            equipoId = ""; solicitante = ""; fechaPrestamo = ""
                                        } catch (e: Exception) {
                                            errorMsg = e.message ?: "Error al registrar"
                                            successMsg = null
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryPastel, contentColor = Color.Black)
                        ) {
                            Text("Confirmar Préstamo", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            item {
                HorizontalDivider(color = Color.LightGray)
                Text(
                    text = "Préstamos Activos",
                    color = Color.Black,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(top = 8.dp)
                )
                
                OutlinedTextField(
                    value = searchLoanText,
                    onValueChange = { 
                        searchLoanText = it
                        prestamoViewModel.buscarPrestamosConEquipo(it)
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    placeholder = { Text("Buscar préstamo...", color = Color.Gray) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Black) },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.DarkGray
                    )
                )
            }

            items(prestamosActivos, key = { it.prestamo.id }) { item ->
                PrestamoMejoradoCard(
                    data = item,
                    onDevolver = {
                        val fechaActual = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                        scope.launch {
                            try {
                                prestamoViewModel.registrarDevolucion(item.prestamo, fechaActual)
                                successMsg = "Devolución registrada correctamente"
                                errorMsg = null
                            } catch (e: Exception) {
                                errorMsg = "Error al devolver: ${e.message}"
                                successMsg = null
                            }
                        }
                    },
                    onEdit = { prestamoAEditar = item.prestamo }
                )
            }
            
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }

        // Diálogo de Edición de Préstamo
        prestamoAEditar?.let { prestamo ->
            EditPrestamoDialog(
                prestamo = prestamo,
                onDismiss = { prestamoAEditar = null },
                onConfirm = { updatedPrestamo ->
                    prestamoViewModel.actualizar(updatedPrestamo)
                    prestamoAEditar = null
                }
            )
        }
    }
}

@Composable
fun EditPrestamoDialog(
    prestamo: Prestamo,
    onDismiss: () -> Unit,
    onConfirm: (Prestamo) -> Unit
) {
    var solicitante by remember { mutableStateOf(prestamo.solicitante) }
    var fecha by remember { mutableStateOf(prestamo.fechaPrestamo) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar Información", color = Color.Black, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = solicitante,
                    onValueChange = { solicitante = it },
                    label = { Text("Solicitante") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black, 
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.DarkGray
                    )
                )
                OutlinedTextField(
                    value = fecha,
                    onValueChange = { fecha = it },
                    label = { Text("Fecha (AAAA-MM-DD)") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black, 
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.DarkGray
                    )
                )
            }
        },
        confirmButton = {
            Button(onClick = { 
                onConfirm(Prestamo(
                    id = prestamo.id,
                    equipoId = prestamo.equipoId,
                    solicitante = solicitante,
                    fechaPrestamo = fecha,
                    fechaDevolucion = prestamo.fechaDevolucion
                ))
            }) { Text("Actualizar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar", color = Color.Black) }
        },
        containerColor = Color.White
    )
}

@Composable
fun PrestamoMejoradoCard(
    data: PrestamoConEquipo,
    onDevolver: () -> Unit,
    onEdit: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = data.equipo.nombre,
                        color = Color.Black,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "S/N: ${data.equipo.numeroSerie}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.DarkGray
                    )
                }
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar", tint = PrimaryPastel)
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Black)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Solicitante: ", color = Color.Black, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))
                Text(text = data.prestamo.solicitante, color = Color.Black, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.DateRange, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Black)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Desde: ", color = Color.Black, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))
                Text(text = data.prestamo.fechaPrestamo, color = Color.Black, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onDevolver,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8A80), contentColor = Color.Black),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Delete, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Registrar Devolución", fontWeight = FontWeight.Bold)
            }
        }
    }
}
