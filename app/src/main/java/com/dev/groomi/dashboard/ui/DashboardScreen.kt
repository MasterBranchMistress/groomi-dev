package com.dev.groomi.dashboard.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.customers.ui.CustomersScreen
import com.dev.groomi.customers.viewmodel.AllCustomersUiState
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.layouts.GroomiMainScreen
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.util.UUID

@Composable
fun DashboardScreen(
    customersUiState: AllCustomersUiState,
    onAppointmentClick: (String) -> Unit,
    onViewSchedule: () -> Unit,
    onViewMessages: () -> Unit,
    onAddCustomer: () -> Unit,
    onAddAppointment: () -> Unit,
    onCustomerSelected: (UUID) -> Unit
) {
    SemestaNewsAppTheme(darkTheme = false) {
        GroomiScreenBackground()
        GroomiMainScreen(
            dashboardContent = {
                UserDashboard(
                    onAppointmentClick = onAppointmentClick,
                    onViewSchedule = onViewSchedule,
                    onAddAppointment = onAddAppointment,
                    onAddCustomer = onAddCustomer,
                    onViewMessages = onViewMessages
                )
            },
//        scheduleContent = {
//            ScheduleScreen()
//        },
        customersContent = {
            CustomersScreen(
                customersUiState = customersUiState,
                onCustomerSelected = onCustomerSelected
                )
        },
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
        onViewMessages = { },
        onAddCustomer = { },
        onAddAppointment = { },
        customersUiState = AllCustomersUiState(),
        onCustomerSelected = {}
    )
}

