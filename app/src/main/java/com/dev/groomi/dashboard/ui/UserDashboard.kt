
package com.dev.groomi.dashboard.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.dashboard.dto.dashboard_summary.DashboardSummary
import com.dev.groomi.dashboard.ui.Metrics.BusinessOverview
import com.dev.groomi.dashboard.ui.RecentActivity.RecentActivity
import com.dev.groomi.dashboard.ui.quick_actions.QuickActions
import com.dev.groomi.dashboard.ui.schedule.DailySchedule
import com.dev.groomi.ui.theme.GroomiTheme
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme

@Composable
fun UserDashboard(
    modifier: Modifier = Modifier,
    onAppointmentClick: (String) -> Unit = {},
    onViewSchedule: () -> Unit = {},
    onAddAppointment: () -> Unit = {},
    onAddCustomer: () -> Unit = {},
    onViewMessages: () -> Unit = {},
) {
    val dashboard = DashboardSummary()

    LazyColumn(
        modifier = modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = 16.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        item {
            BusinessOverview(
                metrics = dashboard.metrics
            )
        }

        item {
            DailySchedule(
                appointments = dashboard.appointments,
                onAppointmentClick = onAppointmentClick,
                onViewAllClick = onViewSchedule
            )
        }

        item {
            QuickActions (
                onAddAppointment = onAddAppointment,
                onAddCustomer = onAddCustomer,
                onViewMessages = onViewMessages
            )
        }

        item {
            RecentActivity(
                activities = dashboard.activities
            )
        }
    }
}

@Preview
@Composable
private fun UserDashboardPreview() {
    SemestaUIKitTheme {
        UserDashboard()
    }
}
