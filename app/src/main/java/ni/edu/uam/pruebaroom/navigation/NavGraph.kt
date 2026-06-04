package ni.edu.uam.pruebaroom.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ni.edu.uam.pruebaroom.ui.screens.HomeScreen
import ni.edu.uam.pruebaroom.ui.screens.AddScreen
import ni.edu.uam.pruebaroom.ui.screens.DetailsScreen
import ni.edu.uam.pruebaroom.ui.screens.SettingsScreen
import ni.edu.uam.pruebaroom.viewmodel.EquipoViewModel
import ni.edu.uam.pruebaroom.viewmodel.PrestamoViewModel

@Composable
fun AppNavGraph(
    startDestination: String = "home_screen",
    navController: NavHostController = rememberNavController(),
    viewModelFactory: ViewModelProvider.Factory
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable("home_screen") {
            val equipoViewModel: EquipoViewModel = viewModel(factory = viewModelFactory)
            val prestamoViewModel: PrestamoViewModel = viewModel(factory = viewModelFactory)
            HomeScreen(
                navController = navController,
                equipoViewModel = equipoViewModel,
                prestamoViewModel = prestamoViewModel
            )
        }

        composable("add_screen") {
            val equipoViewModel: EquipoViewModel = viewModel(factory = viewModelFactory)
            AddScreen(
                navController = navController,
                equipoViewModel = equipoViewModel
            )
        }

        composable("details_screen") {
            val equipoViewModel: EquipoViewModel = viewModel(factory = viewModelFactory)
            DetailsScreen(
                navController = navController,
                equipoViewModel = equipoViewModel
            )
        }

        composable("settings_screen") {
            val equipoViewModel: EquipoViewModel = viewModel(factory = viewModelFactory)
            val prestamoViewModel: PrestamoViewModel = viewModel(factory = viewModelFactory)
            SettingsScreen(
                navController = navController,
                equipoViewModel = equipoViewModel,
                prestamoViewModel = prestamoViewModel
            )
        }
    }
}

