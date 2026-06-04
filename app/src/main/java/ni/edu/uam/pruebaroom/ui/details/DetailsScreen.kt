package ni.edu.uam.pruebaroom.ui.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailsScreen(id: Long, onBack: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Detalle del elemento", style = MaterialTheme.typography.titleLarge)
        Text(text = "ID: $id", modifier = Modifier.padding(top = 8.dp))

        Button(onClick = onBack, modifier = Modifier.padding(top = 16.dp)) {
            Text(text = "Volver")
        }
    }
}

