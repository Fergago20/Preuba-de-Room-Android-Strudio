package ni.edu.uam.pruebaroom.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import ni.edu.uam.pruebaroom.ui.theme.*
import ni.edu.uam.pruebaroom.viewmodel.EquipoViewModel
import ni.edu.uam.pruebaroom.viewmodel.PrestamoViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    equipoViewModel: EquipoViewModel,
    prestamoViewModel: PrestamoViewModel
) {
    val equipos by equipoViewModel.equipos.collectAsState()
    val prestamos by prestamoViewModel.prestamos.collectAsState()

    Scaffold(
        topBar = {
            TopBarHome()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundPastel)
                .padding(innerPadding)
        ) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SecondaryPastel
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Column {
                            Text(
                                "¡Bienvenido!",
                                color = Color.Black,
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Gestiona tus préstamos de equipo",
                                color = Color.Black,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    "Estadísticas",
                    color = Color.Black,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard("Equipos", equipos.size.toString(), Color(0xFFA8E6CF), Modifier.weight(1f))
                    StatCard("Préstamos", prestamos.size.toString(), Color(0xFFFFE5B4), Modifier.weight(1f))
                }
            }

            item {
                Text(
                    "Acciones Rápidas",
                    color = Color.Black,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ActionButton(
                        icon = Icons.Filled.Add,
                        title = "Agregar Nuevo Equipo",
                        description = "Registra un nuevo equipo en el inventario",
                        color = Color(0xFFA8E6CF)
                    ) {
                        navController.navigate("add_screen")
                    }

                    ActionButton(
                        icon = Icons.Filled.Person,
                        title = "Inventario",
                        description = "Ver y gestionar todos los equipos",
                        color = AccentPastel
                    ) {
                        navController.navigate("details_screen")
                    }

                    ActionButton(
                        icon = Icons.Filled.Settings,
                        title = "Gestión de Préstamos",
                        description = "Realizar préstamos y devoluciones",
                        color = Color(0xFFFFD3B6)
                    ) {
                        navController.navigate("settings_screen")
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
        }
    }
}

@Composable
fun TopBarHome() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(PrimaryPastel)
            .padding(20.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            "App de Préstamos",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = OnPrimaryPastel
            )
        )
    }
}

@Composable
fun StatCard(title: String, value: String, backgroundColor: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .height(80.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    value,
                    color = Color.Black,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                )
                Text(
                    title,
                    color = Color.Black,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}

@Composable
fun ActionButton(
    icon: ImageVector,
    title: String,
    description: String,
    color: Color,
    onClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = color
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    modifier = Modifier.size(36.dp),
                    tint = Color.Black
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        title,
                        color = Color.Black,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        description,
                        color = Color.Black.copy(alpha = 0.7f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
