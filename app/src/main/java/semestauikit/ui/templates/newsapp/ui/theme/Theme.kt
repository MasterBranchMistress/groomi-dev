package com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme
import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val newsAppLightScheme = lightColorScheme(
    primary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.primaryLight,
    onPrimary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onPrimaryLight,
    primaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.primaryContainerLight,
    onPrimaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onPrimaryContainerLight,
    secondary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.secondaryLight,
    onSecondary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onSecondaryLight,
    secondaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.secondaryContainerLight,
    onSecondaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onSecondaryContainerLight,
    tertiary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.tertiaryLight,
    onTertiary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onTertiaryLight,
    tertiaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.tertiaryContainerLight,
    onTertiaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onTertiaryContainerLight,
    error = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.errorLight,
    onError = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onErrorLight,
    errorContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.errorContainerLight,
    onErrorContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onErrorContainerLight,
    background = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.backgroundLight,
    onBackground = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onBackgroundLight,
    surface = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceLight,
    onSurface = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onSurfaceLight,
    surfaceVariant = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceVariantLight,
    onSurfaceVariant = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onSurfaceVariantLight,
    outline = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.outlineLight,
    outlineVariant = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.outlineVariantLight,
    scrim = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.scrimLight,
    inverseSurface = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.inverseSurfaceLight,
    inverseOnSurface = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.inverseOnSurfaceLight,
    inversePrimary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.inversePrimaryLight,
    surfaceDim = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceDimLight,
    surfaceBright = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceBrightLight,
    surfaceContainerLowest = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerLowestLight,
    surfaceContainerLow = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerLowLight,
    surfaceContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerLight,
    surfaceContainerHigh = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerHighLight,
    surfaceContainerHighest = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerHighestLight,
)

val newsAppDarkScheme = darkColorScheme(
    primary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.primaryDark,
    onPrimary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onPrimaryDark,
    primaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.primaryContainerDark,
    onPrimaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onPrimaryContainerDark,
    secondary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.secondaryDark,
    onSecondary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onSecondaryDark,
    secondaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.secondaryContainerDark,
    onSecondaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onSecondaryContainerDark,
    tertiary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.tertiaryDark,
    onTertiary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onTertiaryDark,
    tertiaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.tertiaryContainerDark,
    onTertiaryContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onTertiaryContainerDark,
    error = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.errorDark,
    onError = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onErrorDark,
    errorContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.errorContainerDark,
    onErrorContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onErrorContainerDark,
    background = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.backgroundDark,
    onBackground = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onBackgroundDark,
    surface = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceDark,
    onSurface = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onSurfaceDark,
    surfaceVariant = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceVariantDark,
    onSurfaceVariant = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.onSurfaceVariantDark,
    outline = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.outlineDark,
    outlineVariant = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.outlineVariantDark,
    scrim = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.scrimDark,
    inverseSurface = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.inverseSurfaceDark,
    inverseOnSurface = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.inverseOnSurfaceDark,
    inversePrimary = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.inversePrimaryDark,
    surfaceDim = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceDimDark,
    surfaceBright = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceBrightDark,
    surfaceContainerLowest = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerLowestDark,
    surfaceContainerLow = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerLowDark,
    surfaceContainer = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerDark,
    surfaceContainerHigh = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerHighDark,
    surfaceContainerHighest = com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.surfaceContainerHighestDark,
)

@Composable
fun SemestaNewsAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable() () -> Unit
) {

    val colorScheme = if (darkTheme){
        newsAppDarkScheme
    } else {
        newsAppLightScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat
                .getInsetsController(window, view)
                .isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}