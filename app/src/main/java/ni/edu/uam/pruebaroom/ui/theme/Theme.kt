package ni.edu.uam.pruebaroom.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// ==================== LIGHT COLORS ====================

private val LightColorScheme = lightColorScheme(

    primary = PrimaryPastel,
    onPrimary = OnPrimaryPastel,

    secondary = SecondaryPastel,
    onSecondary = OnSecondaryPastel,

    tertiary = AccentPastel,
    onTertiary = OnAccentPastel,

    background = BackgroundPastel,
    onBackground = OnBackground,

    surface = SurfacePastel,
    onSurface = OnSurface,

    error = ErrorPastel,

    outline = BorderColor
)

// ==================== DARK COLORS ====================

private val DarkColorScheme = darkColorScheme(

    primary = Color(0xFF8FB3E0),
    onPrimary = Color(0xFF0F172A),

    secondary = Color(0xFFFFC8B5),
    onSecondary = Color(0xFF1E1E1E),

    tertiary = Color(0xFFD1C4E9),
    onTertiary = Color(0xFF111827),

    background = Color(0xFF111827),
    onBackground = Color(0xFFF3F4F6),

    surface = Color(0xFF1F2937),
    onSurface = Color(0xFFF9FAFB),

    error = Color(0xFFEF9A9A),

    outline = Color(0xFF374151)
)

@Composable
fun PruebaRoomTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),

    // Desactivado porque tus colores personalizados se ven mejor
    dynamicColor: Boolean = false,

    content: @Composable () -> Unit
) {

    val colorScheme = when {

        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {

            val context = LocalContext.current

            if (darkTheme)
                dynamicDarkColorScheme(context)
            else
                dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme

        else -> LightColorScheme
    }

    MaterialTheme(

        colorScheme = colorScheme,

        typography = Typography,

        content = content
    )
}