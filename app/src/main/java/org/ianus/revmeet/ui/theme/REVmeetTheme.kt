package org.ianus.revmeet.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.Colors
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme as Material2Theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext

@Composable
fun REVMeetTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography
    ) {
        Material2Theme(
            colors = Colors(
                primary = colorScheme.primary,
                primaryVariant = colorScheme.primaryContainer,
                secondary = colorScheme.secondary,
                secondaryVariant = colorScheme.secondaryContainer,
                background = colorScheme.background,
                surface = colorScheme.surface,
                error = colorScheme.error,
                onPrimary = colorScheme.onPrimary,
                onSecondary = colorScheme.onSecondary,
                onBackground = colorScheme.onBackground,
                onSurface = colorScheme.onSurface,
                onError = colorScheme.onError,
                isLight = !darkTheme
            )
        ) {
            CompositionLocalProvider(LocalContentColor provides colorScheme.onSurface, content = content)
        }
    }
}