package com.dev.groomi.shared.enums

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable

enum class ThemePreference {
    SYSTEM,
    LIGHT,
    DARK
}

@Composable
fun ThemePreference.isDarkTheme(): Boolean {
    return when (this) {
        ThemePreference.SYSTEM -> isSystemInDarkTheme()
        ThemePreference.LIGHT -> false
        ThemePreference.DARK -> true
    }
}