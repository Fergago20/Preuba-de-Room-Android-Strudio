package ni.edu.uam.pruebaroom.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun BottomNavBar(currentRoute: String?, onNavigate: (String) -> Unit, modifier: Modifier = Modifier) {
    NavigationBar(modifier = modifier) {
        NavigationBarItem(
            selected = currentRoute == "dashboard",
            onClick = { onNavigate("dashboard") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") }
        )

        NavigationBarItem(
            selected = currentRoute == "details_screen",
            onClick = { onNavigate("details_screen") },
            icon = { Icon(Icons.Default.List, contentDescription = "Equipos") },
            label = { Text("Inventario") }
        )

        NavigationBarItem(
            selected = currentRoute == "settings_screen",
            onClick = { onNavigate("settings_screen") },
            icon = { Icon(Icons.Default.Refresh, contentDescription = "Préstamos") },
            label = { Text("Préstamos") }
        )
    }
}
