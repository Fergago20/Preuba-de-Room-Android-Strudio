package ni.edu.uam.pruebaroom.ui.dashboard

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(onNavigateToDetails: (Long) -> Unit, onNavigateToSettings: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Dashboard", style = MaterialTheme.typography.titleLarge)
        Button(onClick = onNavigateToSettings, modifier = Modifier.padding(top = 8.dp)) {
            Text(text = "Ajustes")
        }

        // Lista de ejemplo
        val items = listOf(1L, 2L, 3L)
        LazyColumn(modifier = Modifier.padding(top = 12.dp)) {
            items(items) { id ->
                Card(modifier = Modifier
                    .padding(8.dp)
                    .clickable { onNavigateToDetails(id) }) {
                    Text(text = "Elemento #$id", modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}

