package com.dev.groomi.dashboard.repository

import com.dev.groomi.dashboard.dto.appearance.ChangeAppearanceResponse
import com.dev.groomi.shared.enums.ThemePreference
import com.dev.groomi.shared.network.ApiResponse


sealed interface UpdateThemeResult{
    data class  Success(val message: ApiResponse<ChangeAppearanceResponse> ): UpdateThemeResult
    data class Failure(val error: String): UpdateThemeResult
}

interface DashboardRepositoryInterface {

    suspend fun loadUserDashboard(
    ): LoadUserDashboardResult

    suspend fun updateAppTheme(themePreference: ThemePreference): UpdateThemeResult
}

