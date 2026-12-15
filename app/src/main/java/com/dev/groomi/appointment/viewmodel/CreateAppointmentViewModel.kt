package com.dev.groomi.appointment.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import com.dev.groomi.appointment.repository.AppointmentRepositoryInterface
import com.dev.groomi.appointment.repository.CreateAppointmentResult
import com.dev.groomi.appointment.ui.components.AppointmentServiceOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.CustomerDropdownOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.GroomerDropdownOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.PetDropdownOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.ServiceDropdownOption
import com.dev.groomi.customers.viewmodel.OwnerSummaryUiState
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.pets.viewmodel.PetUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
data class CreateAppointmentUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val businessId: UUID = UUID.randomUUID(),
    val customerId: UUID =  UUID.randomUUID(),
    val petId: UUID = UUID.randomUUID(),
    val assignedGroomerId: UUID? =  null,
    val groomerDropdownOption: List<GroomerDropdownOption> = emptyList(),
    val serviceIds: List<UUID>? =  null,
    val appointmentDate: LocalDate = LocalDate.now(),
    val appointmentTime: String = "",
    val endDate: String = "",
    val notes: String = "",
    val calculatedEndTime: String = "",
    val availableServices: List<AppointmentServiceOption> = emptyList(),
    val totalDurationMinutes: Int = 0,
)

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class CreateAppointmentViewModel @Inject constructor(
    private val repository: AppointmentRepositoryInterface
) : ViewModel() {


    private val _uiState = MutableStateFlow(CreateAppointmentUiState())
    val uiState: StateFlow<CreateAppointmentUiState> = _uiState.asStateFlow()

    private val _dashboardUiState = MutableStateFlow(DashboardUiState())
    val dashboardUiState: StateFlow<DashboardUiState> =  _dashboardUiState.asStateFlow()
    private val _petUiState = MutableStateFlow(PetUiState())
    val petUiState: StateFlow<PetUiState> =  _petUiState.asStateFlow()
    private val _ownerUiState = MutableStateFlow(OwnerSummaryUiState())
    val ownerUiState: StateFlow<OwnerSummaryUiState> = _ownerUiState.asStateFlow()


    private fun calculateTotalDuration(): Int {
        val state = _uiState.value

        return state.availableServices
            .filter { service ->
                state.serviceIds.orEmpty().contains(service.serviceId)
            }
            .sumOf { it.durationMinutes }
    }

    fun onAvailableServicesChange(
        services: List<AppointmentServiceOption>
    ) {
        _uiState.update {it ->
            it.copy(
                availableServices = services,
                totalDurationMinutes = calculateTotalDuration()
            )
        }
    }

    fun onAppointmentTimeChange(appointmentTime: String) {
        _uiState.update {
            it.copy(
                appointmentTime = appointmentTime
            )
        }
    }

    fun onAssignedGroomerIdChange(assignedGroomerId: UUID?) {
        _uiState.update {
            it.copy(
                assignedGroomerId = assignedGroomerId
            )
        }
    }
    fun onServiceIdsChange(serviceIds: List<UUID>?) {
        _uiState.update { it ->
            it.copy(
                serviceIds = serviceIds,
                totalDurationMinutes = it.availableServices
                    .filter { service ->
                        serviceIds.orEmpty().contains(service.serviceId)
                    }
                    .sumOf { it.durationMinutes }
            )
        }
    }
    fun onAppointmentDateChange(appointmentDate: LocalDate) {
        _uiState.update {
            it.copy(
                appointmentDate = appointmentDate
            )
        }
    }
    fun onNotesChange(notes: String) {
        _uiState.update {
            it.copy(
                notes = notes
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun onCreateAppointment(
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ){
       setLoadingState(true)
        try{
            when(val result = repository.createAppointment(
                dashboardUiState.value.businessId,
                ownerUiState.value.ownerId,
                petUiState.value.pet.id,
                uiState.value.assignedGroomerId,
                uiState.value.serviceIds,
                uiState.value.appointmentDate.toString(),
                uiState.value.appointmentTime,
                uiState.value.notes
            )){
                is CreateAppointmentResult.Success -> {
                    setLoadingState(false)
                    onSuccess()
                }

                is CreateAppointmentResult.Failure -> {
                    setLoadingState(false)
                    onFailure(result.error)
                }
            }
        }catch (error: Exception){
            setLoadingState(false)
            _uiState.update {
                it.copy(
                    error = error.message.toString()
                )
            }
        }
    }

    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

