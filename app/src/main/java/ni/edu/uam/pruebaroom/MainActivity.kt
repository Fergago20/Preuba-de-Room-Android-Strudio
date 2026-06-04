package ni.edu.uam.pruebaroom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.room.Room
import ni.edu.uam.pruebaroom.database.AppDataBase
import ni.edu.uam.pruebaroom.navigation.AppNavGraph
import ni.edu.uam.pruebaroom.repositorio.EquipoRepo
import ni.edu.uam.pruebaroom.repositorio.PrestamoRepo
import ni.edu.uam.pruebaroom.ui.theme.PruebaRoomTheme
import ni.edu.uam.pruebaroom.viewmodel.AppViewModelFactory

class MainActivity : ComponentActivity() {
    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDataBase::class.java,
            "prueba_room.db"
        ).build()
    }

    private val viewModelFactory by lazy {
        val equipoRepo = EquipoRepo(database.equipoDao())
        val prestamoRepo = PrestamoRepo(database.prestamoDao(), database.equipoDao())
        AppViewModelFactory(equipoRepo, prestamoRepo)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebaRoomTheme {
                Surface(modifier = Modifier) {
                    AppNavGraph(
                        viewModelFactory = viewModelFactory
                    )
                }
            }
        }
    }
}
