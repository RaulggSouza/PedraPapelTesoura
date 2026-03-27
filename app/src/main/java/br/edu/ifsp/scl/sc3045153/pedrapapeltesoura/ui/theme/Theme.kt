package br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val dark_color_scheme = darkColorScheme(
    primary = primary_dark,
    onPrimary = on_primary_dark,
    primaryContainer = primary_container_dark,
    onPrimaryContainer = on_primary_container_dark,
    secondary = secondary_dark,
    onSecondary = on_secondary_dark,
    secondaryContainer = secondary_container_dark,
    onSecondaryContainer = on_secondary_container_dark,
    background = background_dark,
    onBackground = on_background_dark,
    surface = surface_dark,
    onSurface = on_surface_dark,
)

private val light_color_scheme = lightColorScheme(
    primary = primary_light,
    onPrimary = on_primary_light,
    primaryContainer = primary_container_light,
    onPrimaryContainer = on_primary_container_light,
    secondary = secondary_light,
    onSecondary = on_secondary_light,
    secondaryContainer = secondary_container_light,
    onSecondaryContainer = on_secondary_container_light,
    background = background_light,
    onBackground = on_background_light,
    surface = surface_light,
    onSurface = on_surface_light,
)

@Composable
fun PedraPapelTesouraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> dark_color_scheme
        else -> light_color_scheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
