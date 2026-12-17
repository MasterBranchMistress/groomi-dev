package com.dev.groomi.appointment.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.appointment.repository.AppointmentRepositoryInterface
import com.dev.groomi.appointment.repository.CreateAppointmentResult
import com.dev.groomi.appointment.ui.components.AppointmentServiceOption
import com.dev.groomi.business.dto.dropdown.GroomerDropdownOption
import com.dev.groomi.business.repository.BusinessRepositoryInterface
import com.dev.groomi.business.repository.ReadGroomerDropdownResult
import com.dev.groomi.customers.viewmodel.OwnerSummaryUiState
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.pets.viewmodel.PetUiState
import com.dev.groomi.services.repository.ReadAllServicesResult
import com.dev.groomi.services.repository.ServiceRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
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
    val groomerList: List<GroomerDropdownOption> = emptyList(),
    val totalDurationMinutes: Int = 0
)

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class CreateAppointmentViewModel @Inject constructor(
    private val repository: AppointmentRepositoryInterface,
    private val serviceRepository: ServiceRepositoryInterface,
    private val businessRepository: BusinessRepositoryInterface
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
                        serviceIds.contains(service.serviceId)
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
    fun onCreateAppointment(
        businessId: UUID?,
        customerId: UUID?,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            setLoadingState(true)

            try {
                val appointmentDateTime = LocalDateTime.of(
                    uiState.value.appointmentDate,
                    LocalTime.parse(uiState.value.appointmentTime)
                )

                Log.d("CREATE_APP_DEBUG", "========== REQUEST ==========")
                Log.d("CREATE_APP_DEBUG", "Business ID: $businessId")
                Log.d("CREATE_APP_DEBUG", "Customer ID: $customerId")
                Log.d("CREATE_APP_DEBUG", "Pet ID: ${petUiState.value.pet.id}")
                Log.d("CREATE_APP_DEBUG", "Assigned Groomer: ${uiState.value.assignedGroomerId}")
                Log.d("CREATE_APP_DEBUG", "Service IDs: ${uiState.value.serviceIds}")
                Log.d("CREATE_APP_DEBUG", "Appointment Date: $appointmentDateTime")
                Log.d("CREATE_APP_DEBUG", "Appointment Time: ${uiState.value.appointmentTime}")
                Log.d("CREATE_APP_DEBUG", "Notes: ${uiState.value.notes}")


                val result = repository.createAppointment(
                    businessId,
                    customerId,
                    petUiState.value.pet.id,
                    uiState.value.assignedGroomerId,
                    uiState.value.serviceIds,
                    appointmentDateTime,
                    LocalDateTime.now(),
                    uiState.value.notes
                )

                Log.d("CREATE_APP_DEBUG", "========== RESPONSE ==========")

                when (result) {
                    is CreateAppointmentResult.Success -> {
                        Log.d("CREATE_APP_DEBUG", "Status: SUCCESS")
                        Log.d("CREATE_APP_DEBUG", "Response: ${result.data}")

                        setLoadingState(false)
                        onSuccess()
                    }

                    is CreateAppointmentResult.Failure -> {
                        Log.e("CREATE_APP_DEBUG", "Status: FAILURE")
                        Log.e("CREATE_APP_DEBUG", "Error: ${result.error}")

                        setLoadingState(false)
                        onFailure(result.error)
                    }
                }

            } catch (error: Exception) {
                Log.e("CREATE_APP_DEBUG", "========== EXCEPTION ==========")
                Log.e("CREATE_APP_DEBUG", "Type: ${error::class.java.name}")
                Log.e("CREATE_APP_DEBUG", "Message: ${error.message}")
                Log.e("CREATE_APP_DEBUG", "Stack trace:", error)

                setLoadingState(false)

                _uiState.update {
                    it.copy(error = error.message.toString())
                }

                onFailure(error.message ?: "An unexpected error occurred.")
            }
        }
    }


    fun onReset(){
        _uiState.update {
            it.copy(
                isLoading = false,
                assignedGroomerId = null,
                serviceIds = emptyList(),
                appointmentTime = "",
                notes = ""
            )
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
    fun onLoadGroomers(businessGroupId: UUID?){
        viewModelScope.launch {
            setLoadingState(true)
            try{
                when(val result = businessRepository.readGroomerDropdownOptions(businessGroupId)){
                    is ReadGroomerDropdownResult.Success -> {
                        val groomers =  result.data.data.groomerList.map {
                            groomer ->
                            GroomerDropdownOption(
                                groomer.memberId,
                                groomer.groomerId,
                                groomer.groomerFirstName,
                                groomer.groomerLastName,
                                groomer.userType
                            )
                        }
                        _uiState.update {
                            it.copy(
                                groomerList = groomers
                            )
                        }
                        setLoadingState(false)
                    }
                    is ReadGroomerDropdownResult.Failure -> {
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

