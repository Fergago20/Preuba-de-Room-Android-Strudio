package ni.edu.uam.pruebaroom.navigation

object Destinations {
    const val DASHBOARD = "dashboard"
    const val DETAILS = "details/{id}"
    const val DETAILS_BASE = "details"
    const val SETTINGS = "settings"
}

fun detailsRoute(id: Long) = "details/$id"

