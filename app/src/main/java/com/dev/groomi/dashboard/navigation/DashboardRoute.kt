package com.dev.groomi.dashboard.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.appointment.viewmodel.AppointmentsViewModel
import com.dev.groomi.appointment.viewmodel.UpdateAppointmentViewModel
import com.dev.groomi.auth.viewmodel.DeleteAccountViewModel
import com.dev.groomi.business.viewmodel.AllBusinessesViewModel
import com.dev.groomi.business.viewmodel.CreateBusinessViewModel
import com.dev.groomi.customers.viewmodel.AllOwnersViewModel
import com.dev.groomi.dashboard.ui.DashboardScreen
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.feature.viewmodel.UpdateUserViewModel
import com.dev.groomi.notifications.viewmodel.ReadNotificationsViewModel
import com.dev.groomi.shared.navigation.Screen
import com.dev.groomi.user.viewmodel.ChangePasswordViewModel
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DashboardRoute(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel(),
    customerViewModel: AllOwnersViewModel = hiltViewModel(),
    appointmentsViewModel: AppointmentsViewModel = hiltViewModel(),
    updateAppointmentViewModel: UpdateAppointmentViewModel = hiltViewModel(),
    updateUserViewModel: UpdateUserViewModel = hiltViewModel(),
    allBusinessesViewModel: AllBusinessesViewModel = hiltViewModel(),
    createBusinessViewModel: CreateBusinessViewModel =  hiltViewModel(),
    deleteAccountViewModel: DeleteAccountViewModel =  hiltViewModel(),
    changePasswordViewModel: ChangePasswordViewModel = hiltViewModel(),
    readNotificationsViewModel: ReadNotificationsViewModel =  hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val customersUiState by customerViewModel.uiState.collectAsStateWithLifecycle()
    val appointmentsUiState by appointmentsViewModel.appointmentsUiState.collectAsStateWithLifecycle()
    val updateAppointmentUiState by updateAppointmentViewModel.uiState.collectAsStateWithLifecycle()
    val updateUserUiState by updateUserViewModel.uiState.collectAsStateWithLifecycle()
    val allBusinessesUiState by allBusinessesViewModel.uiState.collectAsStateWithLifecycle()
    val createBusinessUiState by createBusinessViewModel.uiState.collectAsStateWithLifecycle()
    val deleteAccountUiState by deleteAccountViewModel.uiState.collectAsStateWithLifecycle()
    val changePasswordUiState by changePasswordViewModel.uiState.collectAsStateWithLifecycle()
    val readNotificationsUiState by readNotificationsViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadUserDashboard()
        customerViewModel.readAllPetOwners()
    }
    LaunchedEffect(uiState.businessId) {
        uiState.businessId?.let { businessId ->
            appointmentsViewModel.readAllAppointments(businessId)
        }
        uiState.businessGroupId?.let { businessGroupId ->
            allBusinessesViewModel.onLoadAllBusinesses(businessGroupId)
        }
    }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    DashboardScreen(
        onAppointmentClick = {},
        onViewSchedule = {},
        onViewServices = {
            uiState.businessId.let { businessId ->
                navController.navigate(
                    "services/$businessId"
                )
            }
        },
        onAddCustomer = {
            navController.navigate(Screen.AddCustomer.route)
        },
        snackbarHostState = snackbarHostState,
        onAddAppointment = {},
        customersUiState = customersUiState,
        onCustomerSelected = { customerId ->
            navController.navigate(
                Screen.Customer.route.replace(
                    "{customerId}", customerId.toString()
                )
            )
        },
        appointmentsUiState = appointmentsUiState,
        onSearchQueryChange = appointmentsViewModel::onSearchQueryChange,
        onSelectedFilterChange = appointmentsViewModel::onSelectFilterChange,
        updateAppointmentUiState = updateAppointmentUiState,
        onOpenUpdateAppointmentDialog = { appointmentId ->
            updateAppointmentViewModel.initialize(appointmentId, uiState.businessId)
            appointmentsViewModel.onOpenUpdateDialog()
        },
        onServiceSelected = updateAppointmentViewModel::onServiceIdsChange,
        onNotesChange = updateAppointmentViewModel::onNotesChange,
        onGroomerSelected = updateAppointmentViewModel::onAssignedGroomerIdChange,
        onAppointmentTimeChange = updateAppointmentViewModel::onAppointmentTimeChange,
        onAppointmentDateChange = updateAppointmentViewModel::onAppointmentDateChange,
        onDismissUpdateAppointmentDialog = appointmentsViewModel::onCloseUpdateDialog,
        onUpdateAppointment = {
            updateAppointmentViewModel.onUpdateAppointment(
                onSuccess = {
                    appointmentsViewModel.onCloseUpdateDialog()
                    scope.launch {
                        snackbarHostState.showSnackbar("Appointment Successfully Updated")
                    }
                },
                onFailure = { message ->
                    scope.launch {
                        snackbarHostState.showSnackbar("Appointment Could Not Be Updated. Please try again later. $message")
                    }
                }
            )
        },
        onAppointmentStatusChange = updateAppointmentViewModel::onStatusChange,
        onCancellationReasonChange = updateAppointmentViewModel::onCancellationReasonChange,
        dashboardUiState = uiState,
        onEditPersonalInformation = {
            updateUserViewModel.initializeSelf()
            updateUserViewModel.onOpenUpdateUserDialog()
        },
        allBusinessesUiState = allBusinessesUiState,
        onBusinessClick = { businessId ->
            navController.navigate(
                Screen.Business.route.replace(
                    "{businessId}", businessId.toString()
                )
            )


        },
        updateUserUiState = updateUserUiState,
        onFirstNameChangeUpdate = updateUserViewModel::onFirstNameChange,
        onLastNameChangUpdate = updateUserViewModel::onLastNameChange,
        onEmailChangeUpdate = updateUserViewModel::onEmailChange,
        onPhoneNumberChangeUpdate = updateUserViewModel::onPhoneNumberChange,
        onPhotoUrlChangeUpdate = updateUserViewModel::onPhotoUrlChange,
        onUpdateProfile = {
            updateUserViewModel.onUpdateUser()
            updateUserViewModel.onCloseUpdateUserDialog()
            scope.launch {
                snackbarHostState.showSnackbar("Successfully Edited Profile.")
            }
            viewModel.loadUserDashboard()
        },
        onDismissUpdateProfileDialog = updateUserViewModel::onCloseUpdateUserDialog,
        createBusinessUiState = createBusinessUiState,
        onDismissCreateBusinessDialog = createBusinessViewModel::onCloseCreateBusinessDialog,
        onCreateBusinessNameChange = createBusinessViewModel::onNameChange,
        onCreateBusinessEmailChange = createBusinessViewModel::onEmailChange,
        onCreateBusinessPhoneNumberChange = createBusinessViewModel::onPhoneNumberChange,
        onCreateBusinessAddressLine1Change = createBusinessViewModel::onAddressLine1Change,
        onCreateBusinessAddressLine2Change = createBusinessViewModel::onAddressLine2Change,
        onCreateBusinessCityChange = createBusinessViewModel::onCityChange,
        onCreateBusinessPostalCodeChange = createBusinessViewModel::onPostalCodeChange,
        onCreateBusinessStateChange = createBusinessViewModel::onStateChange,
        onCreateBusinessCountryChange = createBusinessViewModel::onCountryChange,
        onCreateBusinessLogoChange = createBusinessViewModel::onBusinessLogoChange,
        onCreateNewBusiness = {
            createBusinessViewModel.onCreateBusiness()
            createBusinessViewModel.onCloseCreateBusinessDialog()
            scope.launch {
                snackbarHostState.showSnackbar(
                    "Business Successfully Created."
                )
            }
        },
        onOpenCreateBusinessDialog = createBusinessViewModel::onOpenCreateBusinessDialog,
        onOpenDeleteAccountDialog = deleteAccountViewModel::onOpenDeleteAccountDialog,
        onOpenChangePasswordDialog = changePasswordViewModel::onOpenChangePasswordDialog,
        deleteAccountUiState = deleteAccountUiState,
        onDismissDeleteAccountDialog = deleteAccountViewModel::onCloseDeleteAccountDialog,
        onDeleteAccount = {
            deleteAccountViewModel.onDeleteAccount(uiState.userId)
            navController.navigate(Screen.Login.route)
            scope.launch {
                snackbarHostState.showSnackbar(
                    "Account Deleted Successfully."
                )
            }
        },
        changePasswordUiState = changePasswordUiState,
        onUpdatePassword = {
            changePasswordViewModel.onSavePassword()
            viewModel.loadUserDashboard()
            changePasswordViewModel.onCloseChangePasswordDialog()
            scope.launch {
                snackbarHostState.showSnackbar(
                    "Password Successfully Updated."
                )
            }
        },
        onDismissChangePasswordDialog = changePasswordViewModel::onCloseChangePasswordDialog,
        onCurrentPasswordChange = changePasswordViewModel::onCurrentPasswordChange,
        onConfirmPasswordChange = changePasswordViewModel::onConfirmPasswordChange,
        onNewPasswordChange = changePasswordViewModel::onNewPasswordChange,
        onThemeSelected = { theme ->
            viewModel.onSwitchTheme(theme)
            viewModel.updateAppTheme()
        },
        readNotificationUiState = readNotificationsUiState,
        onOpenNotificationsDialog = readNotificationsViewModel::onOpenNotificationsDialog,
        onDismissNotificationDialog = readNotificationsViewModel::onCloseNotificationsDialog,
        onMarkAsRead = readNotificationsViewModel::onMarkAsRead
    )
}