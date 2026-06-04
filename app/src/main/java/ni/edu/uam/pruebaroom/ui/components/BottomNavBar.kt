package ni.edu.uam.pruebaroom.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun BottomNavBar(currentRoute: String?, onNavigate: (String) -> Unit, modifier: Modifier = Modifier) {
    NavigationBar(modifier = modifier) {
        NavigationBarItem(
            selected = currentRoute == "dashboard",
            onClick = { onNavigate("dashboard") },
            icon = { /* icono opcional */ },
            label = { Text("Inicio") }
        )

        NavigationBarItem(
            selected = currentRoute == "equipos",
            onClick = { onNavigate("equipos") },
            icon = { /* icono opcional */ },
            label = { Text("Equipos") }
        )

        NavigationBarItem(
            selected = currentRoute == "prestamos",
            onClick = { onNavigate("prestamos") },
            icon = { /* icono opcional */ },
            label = { Text("Prestamos") }
        )
    }
}

