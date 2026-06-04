package ni.edu.uam.pruebaroom.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ni.edu.uam.pruebaroom.ui.dashboard.DashboardScreen
import ni.edu.uam.pruebaroom.ui.details.DetailsScreen
import ni.edu.uam.pruebaroom.ui.settings.SettingsScreen

@Composable
fun AppNavGraph(startDestination: String = Destinations.DASHBOARD, navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(Destinations.DASHBOARD) {
            DashboardScreen(onNavigateToDetails = { id -> navController.navigate(detailsRoute(id)) }, onNavigateToSettings = { navController.navigate(Destinations.SETTINGS) })
        }

        composable(
            route = Destinations.DETAILS,
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L
            DetailsScreen(id = id, onBack = { navController.popBackStack() })
        }

        composable(Destinations.SETTINGS) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}

