package com.dev.groomi.dashboard.dto.appearance

import com.dev.groomi.shared.enums.ThemePreference

data class ChangeAppearanceRequest(
    val themePreference: ThemePreference,
    val groomerToken: String
)
