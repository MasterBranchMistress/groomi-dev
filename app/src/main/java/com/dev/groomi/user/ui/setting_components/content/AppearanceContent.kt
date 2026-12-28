package com.dev.groomi.user.ui.setting_components.content

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.shared.enums.ThemePreference


@Composable
fun AppearanceContent(
    dashboardUiState: DashboardUiState,
    onThemeSelected: (ThemePreference) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Appearance",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Choose how Groomr looks on your device.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        ThemePreferenceItem(
            title = "System Default",
            description = "Follow your device's appearance settings.",
            selected = dashboardUiState.themePreference == ThemePreference.SYSTEM,
            onClick = { onThemeSelected(ThemePreference.SYSTEM) }
        )

        HorizontalDivider()

        ThemePreferenceItem(
            title = "Light",
            description = "Always use the light theme.",
            selected = dashboardUiState.themePreference == ThemePreference.LIGHT,
            onClick = { onThemeSelected(ThemePreference.LIGHT) }
        )

        HorizontalDivider()

        ThemePreferenceItem(
            title = "Dark",
            description = "Always use the dark theme.",
            selected = dashboardUiState.themePreference == ThemePreference.DARK,
            onClick = { onThemeSelected(ThemePreference.DARK) }
        )
    }
}

@Composable
private fun ThemePreferenceItem(
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        RadioButton(
            selected = selected,
            onClick = onClick
        )
    }
}
