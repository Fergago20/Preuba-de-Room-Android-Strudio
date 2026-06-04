package ni.edu.uam.pruebaroom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import ni.edu.uam.pruebaroom.navigation.AppNavGraph
import ni.edu.uam.pruebaroom.ui.theme.PruebaRoomTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebaRoomTheme {
                val navController = rememberNavController()
                Surface(modifier = Modifier) {
                    AppNavGraph(navController = navController)
                }
            }
        }
    }
}

