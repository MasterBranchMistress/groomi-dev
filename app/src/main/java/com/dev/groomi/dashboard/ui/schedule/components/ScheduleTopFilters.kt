package com.dev.groomi.dashboard.ui.schedule.components

import android.util.Log
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Work
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScheduleTopFilters(
    selectedFilter: String = "All",
    onFilterSelected: (String) -> Unit
) {
    val filters = listOf(
        "All",
        "Today's Work",
        "In_Progress",
        "Completed",
        "Confirmed",
        "Pending",
        "Cancelled"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        filters.forEach { filter ->
            ScheduleFilterChip(
                title = filter,
                icon = when (filter) {
                    "All" -> Icons.AutoMirrored.Outlined.List
                    "Today's Work" -> Icons.Outlined.Work
                    "In Progress" -> Icons.Outlined.Bolt
                    "Completed" -> Icons.Outlined.Checklist
                    "Confirmed" -> Icons.Outlined.CheckCircle
                    "Pending" -> Icons.Outlined.Schedule
                    "Cancelled" -> Icons.Outlined.Block
                    else -> Icons.Outlined.FilterList
                },
                selected = selectedFilter == filter,
                onClick = {
                    onFilterSelected(filter)
                    Log.d("FILTER: ", filter)
                }
            )
        }
    }
}