package com.dev.groomi.dashboard.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.shared.ui.layouts.GroomiMainScreen
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

@Composable
fun DashboardScreen(
    onAppointmentClick: (String) -> Unit,
    onViewSchedule: () -> Unit,
    onAddPet: () -> Unit,
    onAddCustomer: () -> Unit,
    onAddAppointment: () -> Unit
) {
    SemestaNewsAppTheme(darkTheme = true) {
        GroomiMainScreen(
            dashboardContent = {
                UserDashboard(
                    onAppointmentClick = onAppointmentClick,
                    onViewSchedule = onViewSchedule,
                    onAddAppointment = onAddAppointment,
                    onAddCustomer = onAddCustomer,
                    onAddPet = onAddPet
                )
            },
//        scheduleContent = {
//            ScheduleScreen()
//        },
//        customersContent = {
//            CustomersScreen()
//        },
//        accountContent = {
//            AccountScreen()
//        }
        )
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    DashboardScreen(
        onAppointmentClick = { },
        onViewSchedule = { },
        onAddPet = { },
        onAddCustomer = { },
        onAddAppointment = { }
    )
}

