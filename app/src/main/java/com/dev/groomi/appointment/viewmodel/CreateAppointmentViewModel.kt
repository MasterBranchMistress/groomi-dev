package com.dev.groomi.appointment.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.appointment.repository.AppointmentRepositoryInterface
import com.dev.groomi.appointment.repository.CreateAppointmentResult
import com.dev.groomi.appointment.ui.components.AppointmentServiceOption
import com.dev.groomi.customers.viewmodel.OwnerSummaryUiState
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.pets.viewmodel.PetUiState
import com.dev.groomi.services.repository.ReadAllServicesResult
import com.dev.groomi.services.repository.ServiceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
data class CreateAppointmentUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val businessId: UUID? = null,
    val customerId: UUID? = null,
    val petId: UUID? = null,
    val assignedGroomerId: UUID? = null,
    val serviceIds: List<UUID> = emptyList(),
    val appointmentDate: LocalDate = LocalDate.now(),
    val appointmentTime: String = "",
    val endDate: String = "",
    val notes: String = "",
    val calculatedEndTime: String = "",
    val availableServices: List<AppointmentServiceOption> = emptyList(),
    val totalDurationMinutes: Int = 0
)

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class CreateAppointmentViewModel @Inject constructor(
    private val repository: AppointmentRepositoryInterface,
    private val serviceRepository: ServiceRepository
) : ViewModel() {


    private val _uiState = MutableStateFlow(CreateAppointmentUiState())
    val uiState: StateFlow<CreateAppointmentUiState> = _uiState.asStateFlow()

    private val _dashboardUiState = MutableStateFlow(DashboardUiState())
    val dashboardUiState: StateFlow<DashboardUiState> =  _dashboardUiState.asStateFlow()
    private val _petUiState = MutableStateFlow(PetUiState())
    val petUiState: StateFlow<PetUiState> =  _petUiState.asStateFlow()
    private val _ownerUiState = MutableStateFlow(OwnerSummaryUiState())
    val ownerUiState: StateFlow<OwnerSummaryUiState> = _ownerUiState.asStateFlow()

    fun onAvailableServicesChange(
        services: List<AppointmentServiceOption>
    ) {
        _uiState.update { state ->
            val duration = services
                .filter { service ->
                    service.serviceId in state.serviceIds.orEmpty()
                }
                .sumOf { it.durationMinutes }

            state.copy(
                availableServices = services,
                totalDurationMinutes = duration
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
    fun onServiceIdsChange(serviceIds: List<UUID>) {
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

    fun onLoadAvailableServices(businessId: UUID?) {
        viewModelScope.launch {
            setLoadingState(true)
            try{
                when (val result = serviceRepository.readAllServices(businessId)) {
                    is ReadAllServicesResult.Success -> {
                        val services = result.data.data.services.map { service ->
                            AppointmentServiceOption(
                                serviceId = service.serviceId,
                                name = service.name,
                                price = service.price,
                                durationMinutes = service.duration
                            )
                        }

                        _uiState.update {
                            it.copy(
                                availableServices = services
                            )
                        }
                        setLoadingState(false)
                    }

                    is ReadAllServicesResult.Failure -> {
                        setLoadingState(false)
                        _uiState.update {
                            it.copy(error = result.error)
                        }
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
    }


    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

