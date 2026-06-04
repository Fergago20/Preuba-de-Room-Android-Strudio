package ni.edu.uam.pruebaroom.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import ni.edu.uam.pruebaroom.ui.theme.PrimaryPastel

@Composable
fun BottomNavBar(currentRoute: String?, onNavigate: (String) -> Unit, modifier: Modifier = Modifier) {
    NavigationBar(
        modifier = modifier,
        containerColor = Color.White
    ) {
        val items = listOf(
            Triple("home_screen", Icons.Default.Home, "Inicio"),
            Triple("details_screen", Icons.Default.List, "Inventario"),
            Triple("settings_screen", Icons.Default.Refresh, "Préstamos")
        )

        items.forEach { (route, icon, label) ->
            NavigationBarItem(
                selected = currentRoute == route,
                onClick = { onNavigate(route) },
                icon = { Icon(icon, contentDescription = label, tint = Color.Black) },
                label = { Text(label, color = Color.Black) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Black,
                    unselectedIconColor = Color.Gray,
                    selectedTextColor = Color.Black,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = PrimaryPastel.copy(alpha = 0.5f)
                )
            )
        }
    }
}
