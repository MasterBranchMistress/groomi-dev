package com.dev.groomi.dashboard.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.appointment.viewmodel.AppointmentsUiState
import com.dev.groomi.appointment.viewmodel.UpdateAppointmentUiState
import com.dev.groomi.auth.viewmodel.DeleteAccountUiState
import com.dev.groomi.business.viewmodel.AllBusinessesUiState
import com.dev.groomi.business.viewmodel.CreateBusinessUiState
import com.dev.groomi.customers.ui.CustomersScreen
import com.dev.groomi.customers.viewmodel.AllCustomersUiState
import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus
import com.dev.groomi.dashboard.ui.schedule.ScheduleScreen
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.feature.viewmodel.UpdateUserUiState
import com.dev.groomi.notifications.ui.modals.NotificationsDialog
import com.dev.groomi.notifications.viewmodel.ReadNotificationsUiState
import com.dev.groomi.shared.enums.ThemePreference
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.layouts.GroomiMainScreen
import com.dev.groomi.user.ui.UserSettingsScreen
import com.dev.groomi.user.viewmodel.ChangePasswordUiState
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.time.LocalDate
import java.time.LocalTime
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DashboardScreen(
    dashboardUiState: DashboardUiState,
    customersUiState: AllCustomersUiState,
    appointmentsUiState: AppointmentsUiState,
    updateAppointmentUiState: UpdateAppointmentUiState,
    allBusinessesUiState: AllBusinessesUiState,
    createBusinessUiState: CreateBusinessUiState,
    deleteAccountUiState: DeleteAccountUiState,
    changePasswordUiState: ChangePasswordUiState,
    updateUserUiState: UpdateUserUiState,
    readNotificationUiState: ReadNotificationsUiState,
    onOpenNotificationsDialog: () -> Unit,
    onAppointmentClick: (String) -> Unit,
    onViewSchedule: () -> Unit,
    onViewServices: () -> Unit,
    onAddCustomer: () -> Unit,
    onAddAppointment: () -> Unit,
    onCustomerSelected: (UUID) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectedFilterChange: (String) -> Unit,
    onOpenUpdateAppointmentDialog: (UUID?) -> Unit,
    onServiceSelected: (List<UUID>?) -> Unit,
    onNotesChange: (String?) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onAppointmentTimeChange: (LocalTime?) -> Unit,
    onAppointmentDateChange: (LocalDate?) -> Unit,
    onDismissUpdateAppointmentDialog: () -> Unit,
    onUpdateAppointment: () -> Unit,
    onCancellationReasonChange: (String) -> Unit,
    onAppointmentStatusChange: (AppointmentStatus) -> Unit,
    onEditPersonalInformation: () -> Unit,
    onBusinessClick: (UUID) -> Unit,
    onFirstNameChangeUpdate: (String) -> Unit,
    onLastNameChangUpdate: (String) -> Unit,
    onEmailChangeUpdate:(String) -> Unit,
    onPhoneNumberChangeUpdate:(String?) -> Unit,
    onPhotoUrlChangeUpdate:(String?) -> Unit,
    onDismissUpdateProfileDialog: () -> Unit,
    onUpdateProfile: () -> Unit,
    onDismissCreateBusinessDialog: () -> Unit,
    onCreateBusinessNameChange: (String) -> Unit,
    onCreateBusinessEmailChange: (String) -> Unit,
    onCreateBusinessPhoneNumberChange: (String?) -> Unit,
    onCreateBusinessAddressLine1Change: (String?) -> Unit,
    onCreateBusinessAddressLine2Change: (String?) -> Unit,
    onCreateBusinessCityChange: (String?) -> Unit,
    onCreateBusinessPostalCodeChange: (String?) -> Unit,
    onCreateBusinessStateChange: (String?) -> Unit,
    onCreateBusinessCountryChange: (String?) -> Unit,
    onCreateBusinessLogoChange: (String?) -> Unit,
    onCreateNewBusiness: () -> Unit,
    onOpenCreateBusinessDialog: () -> Unit,
    onOpenDeleteAccountDialog: () -> Unit,
    onOpenChangePasswordDialog: () -> Unit,
    onDismissDeleteAccountDialog: () -> Unit,
    onDismissNotificationDialog: () -> Unit,
    onDeleteAccount: () -> Unit,
    onUpdatePassword: () -> Unit,
    onDismissChangePasswordDialog: () -> Unit,
    onCurrentPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onNewPasswordChange: (String) -> Unit,
    onThemeSelected: (ThemePreference) -> Unit,
    onMarkAsRead: (UUID) -> Unit,
    snackbarHostState: SnackbarHostState,
) {
    SemestaNewsAppTheme(darkTheme = dashboardUiState.themePreference.isDarkTheme()) {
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
                    onSearchQueryChange = onSearchQueryChange,
                    onSelectedFilterChange = onSelectedFilterChange,
                    onOpenDeleteAppointmentModal = {},
                    updateAppointmentUiState = updateAppointmentUiState,
                    onOpenUpdateAppointmentDialog = { appointmentId ->
                        onOpenUpdateAppointmentDialog(appointmentId)
                    },
                    onServiceSelected = onServiceSelected,
                    onGroomerSelected = onGroomerSelected,
                    onNotesChange = onNotesChange,
                    onAppointmentTimeChange = onAppointmentTimeChange,
                    onAppointmentDateChange = onAppointmentDateChange,
                    onDismissUpdateAppointmentDialog = onDismissUpdateAppointmentDialog,
                    onUpdateAppointment = onUpdateAppointment,
                    onAppointmentStatusChange = onAppointmentStatusChange,
                    onCancellationReasonChange = onCancellationReasonChange
                )
            },
            customersContent = {
                CustomersScreen(
                    customersUiState = customersUiState,
                    onCustomerSelected = onCustomerSelected,
                    snackbarHostState = snackbarHostState
                )
            },
            accountContent = {
                UserSettingsScreen(
                    dashboardUiState = dashboardUiState,
                    onEditPersonalInformation = onEditPersonalInformation,
                    allBusinessesUiState = allBusinessesUiState,
                    onBusinessClick = onBusinessClick,
                    updateUserUiState = updateUserUiState,
                    onFirstNameChange = onFirstNameChangeUpdate,
                    onLastNameChange = onLastNameChangUpdate,
                    onEmailChange = onEmailChangeUpdate,
                    onPhoneNumberChange = onPhoneNumberChangeUpdate,
                    onChangePhotoUrl = onPhotoUrlChangeUpdate,
                    onDismissUpdateProfileDialog = onDismissUpdateProfileDialog,
                    onUpdateProfile = onUpdateProfile,
                    snackbarHostState = snackbarHostState,
                    createBusinessUiState = createBusinessUiState,
                    onDismissCreateBusinessDialog = onDismissCreateBusinessDialog,
                    onCreateBusinessNameChange = onCreateBusinessNameChange,
                    onCreateBusinessEmailChange = onCreateBusinessEmailChange,
                    onCreateBusinessPhoneNumberChange = onCreateBusinessPhoneNumberChange,
                    onCreateBusinessAddressLine1Change = onCreateBusinessAddressLine1Change,
                    onCreateBusinessAddressLine2Change = onCreateBusinessAddressLine2Change,
                    onCreateBusinessCityChange = onCreateBusinessCityChange,
                    onCreateBusinessPostalCodeChange = onCreateBusinessPostalCodeChange,
                    onCreateBusinessStateChange = onCreateBusinessStateChange,
                    onCreateBusinessCountryChange = onCreateBusinessCountryChange,
                    onCreateBusinessLogoChange = onCreateBusinessLogoChange,
                    onCreateNewBusiness = onCreateNewBusiness,
                    onOpenCreateBusinessDialog = onOpenCreateBusinessDialog,
                    onOpenDeleteAccountDialog = onOpenDeleteAccountDialog,
                    deleteAccountUiState = deleteAccountUiState,
                    onDismissDeleteAccountDialog = onDismissDeleteAccountDialog,
                    onDeleteAccount = onDeleteAccount,
                    changePasswordUiState = changePasswordUiState,
                    onDismissChangePasswordDialog = onDismissChangePasswordDialog,
                    onUpdatePassword = onUpdatePassword,
                    onCurrentPasswordChange = onCurrentPasswordChange,
                    onNewPasswordChange = onNewPasswordChange,
                    onConfirmPasswordChange = onConfirmPasswordChange,
                    onOpenChangePasswordDialog = onOpenChangePasswordDialog,
                    onThemeSelected = onThemeSelected
                )
            },
            readNotificationsUiState = readNotificationUiState,
            onOpenNotificationsDialog = onOpenNotificationsDialog
        )

        if(readNotificationUiState.notificationsDialogIsOpen){
            NotificationsDialog(
                uiState = readNotificationUiState,
                onDismiss = onDismissNotificationDialog,
                onMarkAsRead = onMarkAsRead
            )
        }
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
        onSearchQueryChange = {},
        onSelectedFilterChange = {},
        updateAppointmentUiState = UpdateAppointmentUiState(),
        onOpenUpdateAppointmentDialog = {},
        onServiceSelected = {},
        onNotesChange = {},
        onGroomerSelected = {},
        onAppointmentTimeChange = {},
        onAppointmentDateChange = {},
        onDismissUpdateAppointmentDialog = {},
        onUpdateAppointment = {},
        onAppointmentStatusChange = {},
        onCancellationReasonChange = {},
        dashboardUiState = DashboardUiState(),
        onEditPersonalInformation = {},
        allBusinessesUiState = AllBusinessesUiState(),
        onBusinessClick = {},
        updateUserUiState = UpdateUserUiState(),
        onFirstNameChangeUpdate = {},
        onLastNameChangUpdate = {},
        onEmailChangeUpdate = {},
        onPhoneNumberChangeUpdate = {},
        onPhotoUrlChangeUpdate = {},
        onUpdateProfile = {},
        onDismissUpdateProfileDialog = { },
        createBusinessUiState = CreateBusinessUiState(),
        onDismissCreateBusinessDialog = {},
        onCreateBusinessNameChange = {},
        onCreateBusinessEmailChange = {},
        onCreateBusinessPhoneNumberChange = {},
        onCreateBusinessAddressLine1Change = {},
        onCreateBusinessAddressLine2Change = {},
        onCreateBusinessCityChange = {},
        onCreateBusinessPostalCodeChange = {},
        onCreateBusinessStateChange = {},
        onCreateBusinessCountryChange = {},
        onCreateBusinessLogoChange = {},
        onCreateNewBusiness = {},
        onOpenCreateBusinessDialog = {},
        onOpenDeleteAccountDialog = {},
        onOpenChangePasswordDialog = {},
        deleteAccountUiState = DeleteAccountUiState(),
        onDismissDeleteAccountDialog = {},
        onDeleteAccount = {},
        changePasswordUiState = ChangePasswordUiState(),
        onUpdatePassword = {},
        onDismissChangePasswordDialog = {},
        onCurrentPasswordChange = {},
        onConfirmPasswordChange = {},
        onNewPasswordChange = {},
        onThemeSelected = {},
        readNotificationUiState = ReadNotificationsUiState(),
        onOpenNotificationsDialog = {},
        onDismissNotificationDialog = {},
        onMarkAsRead = {}
    )
}

