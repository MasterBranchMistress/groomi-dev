package com.dev.groomi.dashboard.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.appointment.viewmodel.AppointmentsUiState
import com.dev.groomi.appointment.viewmodel.CreateAppointmentUiState
import com.dev.groomi.customers.ui.CustomersScreen
import com.dev.groomi.customers.viewmodel.AllCustomersUiState
import com.dev.groomi.dashboard.ui.schedule.ScheduleScreen
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.layouts.GroomiMainScreen
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.time.LocalDate
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DashboardScreen(
    customersUiState: AllCustomersUiState,
    createAppointmentUiState: CreateAppointmentUiState,
    appointmentsUiState: AppointmentsUiState,
    onAppointmentClick: (String) -> Unit,
    onViewSchedule: () -> Unit,
    onViewServices: () -> Unit,
    onAddCustomer: () -> Unit,
    onAddAppointment: () -> Unit,
    onCreateAppointment: () -> Unit,
    onCloseCreateAppointmentDialog: () -> Unit,
    onCustomerSelected: (UUID) -> Unit,
    onPetSelected: (UUID) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onServiceSelected: (List<UUID>) -> Unit,
    onAppointmentDateChange: (LocalDate) -> Unit,
    onAppointmentTimeChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    snackbarHostState: SnackbarHostState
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
                    onViewServices = onViewServices
                )
            },
        scheduleContent = {
            ScheduleScreen(
                modifier = Modifier,
                snackbarHostState = snackbarHostState,
                uiState = appointmentsUiState,
                onAddAppointment = onCreateAppointment,
                createAppointmentsUiState = createAppointmentUiState,
                onCloseCreateAppointmentDialog = onCloseCreateAppointmentDialog,
                onCustomerSelected = onCustomerSelected,
                onPetSelected = onPetSelected,
                onServiceSelected = onServiceSelected,
                onGroomerSelected = onGroomerSelected,
                onAppointmentDateChange = onAppointmentDateChange,
                onAppointmentTimeChange = onAppointmentTimeChange,
                onNotesChange = onNotesChange
            )
        },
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

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun HomeScreenPreview() {
    DashboardScreen(
        onAppointmentClick = { },
        onViewSchedule = { },
        onViewServices = { },
        onAddCustomer = { },
        onAddAppointment = { },
        customersUiState = AllCustomersUiState(),
        onCustomerSelected = {},
        snackbarHostState = SnackbarHostState(),
        appointmentsUiState = AppointmentsUiState(),
        createAppointmentUiState = CreateAppointmentUiState(),
        onCloseCreateAppointmentDialog = {},
        onCreateAppointment = {},
        onPetSelected = {},
        onGroomerSelected = {},
        onServiceSelected = {},
        onAppointmentDateChange = {},
        onAppointmentTimeChange = {},
        onNotesChange = {}
    )
}

