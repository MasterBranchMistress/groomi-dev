package com.dev.groomi.dashboard.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.customers.navigation.CustomerListRoute
import com.dev.groomi.customers.viewmodel.AllCustomersUiState
import com.dev.groomi.shared.navigation.Screen
import com.dev.groomi.shared.ui.layouts.GroomiMainScreen
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

@Composable
fun DashboardScreen(
    customersUiState: AllCustomersUiState,
    onAppointmentClick: (String) -> Unit,
    onViewSchedule: () -> Unit,
    onAddPet: () -> Unit,
    onAddCustomer: () -> Unit,
    onAddAppointment: () -> Unit,
    onCustomerSelected: (String) -> Unit,
) {
    SemestaNewsAppTheme() {
        GroomiMainScreen(
            dashboardContent = {
                UserDashboard(
                    onAppointmentClick = onAppointmentClick,
                    onViewSchedule = onViewSchedule,
                    onAddAppointment = onAddAppointment,
                    onAddCustomer = onAddCustomer,
                    onCustomerSelected = onCustomerSelected,
                    onAddPet = onAddPet
                )
            },
//        scheduleContent = {
//            ScheduleScreen()
//        },
        customersContent = {
            CustomerListRoute()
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
        onAddPet = { },
        onAddCustomer = { },
        onAddAppointment = { },
        onCustomerSelected = {},
        customersUiState = AllCustomersUiState()
    )
}

