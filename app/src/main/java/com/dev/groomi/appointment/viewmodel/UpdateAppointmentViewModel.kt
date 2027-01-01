package com.dev.groomi.appointment.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.appointment.dto.read.AppointmentCustomerResponse
import com.dev.groomi.appointment.dto.read.AppointmentPetResponse
import com.dev.groomi.appointment.dto.read.ReadAppointmentResponse
import com.dev.groomi.appointment.dto.update.UpdateAppointmentRequest
import com.dev.groomi.appointment.repository.AppointmentRepository
import com.dev.groomi.appointment.repository.AppointmentRepositoryInterface
import com.dev.groomi.appointment.repository.ReadAppointmentResult
import com.dev.groomi.appointment.repository.UpdateAppointmentResult
import com.dev.groomi.appointment.ui.components.AppointmentServiceOption
import com.dev.groomi.business.dto.dropdown.GroomerDropdownOption
import com.dev.groomi.business.repository.BusinessRepository
import com.dev.groomi.business.repository.ReadGroomerDropdownResult
import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus
import com.dev.groomi.services.repository.ReadAllServicesResult
import com.dev.groomi.services.repository.ServiceRepository
import com.dev.groomi.shared.utils.toDisplayDate
import com.dev.groomi.shared.utils.toDisplayTime
import com.dev.groomi.shared.utils.toLocalDateTimeOrNull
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
data class UpdateAppointmentUiState(
    val customer: AppointmentCustomerResponse? = null,
    val pet: AppointmentPetResponse? = null,
    val appointment: ReadAppointmentResponse? = null,
    val isLoading: Boolean = false,
    val appointmentId: UUID? = null,
    val error: String = "",
    val businessId: UUID? = null,
    val customerId: UUID? = null,
    val petId: UUID? = null,
    val assignedGroomerId: UUID? = null,
    val serviceIds: List<UUID>? = emptyList(),
    val chosenAppointmentDate: String = "",
    val appointmentDate: LocalDate? = LocalDate.now(),
    val chosenAppointmentTime: String = "",
    val appointmentTime: LocalTime? = LocalTime.now(),
    val notes: String? = "",
    val appointmentEndTime: String? = "",
    val calculatedEndTime: String = "",
    val availableServices: List<AppointmentServiceOption> = emptyList(),
    val groomerList: List<GroomerDropdownOption> = emptyList(),
    val cancellationReason: String = "",
    val appointmentIsBeingCancelled: Boolean =  false,
    val appointmentStatus: AppointmentStatus = AppointmentStatus.PENDING,
    val groomerToken: String = "",
    val totalDurationMinutes: Int = 0


)

@HiltViewModel
class UpdateAppointmentViewModel @Inject constructor(
    private val repository: AppointmentRepositoryInterface,
    private val appointmentRepository: AppointmentRepository,
    private val businessRepository: BusinessRepository,
    private val serviceRepository: ServiceRepository
) : ViewModel() {

    @RequiresApi(Build.VERSION_CODES.O)
    private val _uiState = MutableStateFlow(UpdateAppointmentUiState())

    @RequiresApi(Build.VERSION_CODES.O)
    val uiState: StateFlow<UpdateAppointmentUiState> = _uiState.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun initialize(
        appointmentId: UUID?,
        businessId: UUID?
    ) {
        viewModelScope.launch {
            when (val result = appointmentRepository.readAppointment(
                appointmentId
            )) {
                is ReadAppointmentResult.Success -> {
                    val appointment = result.data.data
                    val selectedServiceIds = appointment.serviceIds.map {
                        it.serviceId
                    }

                    _uiState.update {
                        it.copy(
                            serviceIds = selectedServiceIds
                        )
                    }
                    Log.e("BUSINESS ID", appointment.business.id.toString())
                    when (val services = serviceRepository.readAllServices(businessId)) {
                        is ReadAllServicesResult.Success -> {
                            val selectedServiceIds = appointment.serviceIds
                                .map { it.serviceId }
                                .toSet()

                            val availableServices = services.data.data.services.map { service ->
                                AppointmentServiceOption(
                                    serviceId = service.serviceId,
                                    name = service.name,
                                    price = service.price,
                                    durationMinutes = service.duration,
                                )
                            }

                            _uiState.update {
                                it.copy(
                                    availableServices = availableServices,
                                    serviceIds = selectedServiceIds.toList()
                                )
                            }
                        }

                        is ReadAllServicesResult.Failure -> {
                            _uiState.update {
                                it.copy(
                                    isLoading = false,
                                    error = "Unable to get services"
                                )
                            }
                        }
                    }
                    when (val groomers =
                        businessRepository.readGroomerDropdownOptions(appointment.business.businessGroupId)) {
                        is ReadGroomerDropdownResult.Success -> {
                            _uiState.update {
                                it.copy(
                                    groomerList = groomers.data.data.groomerList.map { groomer ->
                                        GroomerDropdownOption(
                                            memberId = groomer.memberId,
                                            groomerId = groomer.groomerId,
                                            groomerFirstName = groomer.groomerFirstName,
                                            groomerLastName = groomer.groomerLastName,
                                            photoUrl = groomer.photoUrl,
                                            userType = groomer.userType
                                        )
                                    }
                                )
                            }
                        }

                        is ReadGroomerDropdownResult.Failure -> {
                            _uiState.update {
                                it.copy(
                                    isLoading = false,
                                    error = "Unable to load groomers"
                                )
                            }
                        }
                    }
                    _uiState.update { currentState ->
                        currentState.copy(
                            appointment = appointment,
                            customer = appointment.customer,
                            pet = appointment.pet,
                            appointmentId = appointmentId,
                            businessId = appointment.business.id,
                            customerId = appointment.customer.id,
                            assignedGroomerId = appointment.assignedGroomer,
                            chosenAppointmentDate = appointment.appointmentDate.toLocalDateTimeOrNull()
                                ?.toLocalDate()
                                .toString(),
                            chosenAppointmentTime = appointment.appointmentDate.toLocalDateTimeOrNull()
                                ?.toLocalTime()
                                .toString(),
                            calculatedEndTime = appointment.endDate.toLocalDateTimeOrNull()
                                ?.toDisplayDate()
                                ?: (("No Date Available") + " " + appointment.endDate.toLocalDateTimeOrNull()
                                    ?.toDisplayTime()),
                            totalDurationMinutes = appointment.serviceIds.sumOf { service ->
                                service.duration
                            },
                            petId = appointment.pet.id,
                            notes = appointment.notes ?: "",
                            isLoading = false,
                            error = ""
                        )
                    }
                }

                is ReadAppointmentResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.error
                        )
                    }
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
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


    @RequiresApi(Build.VERSION_CODES.O)
    fun onStatusChange(status: AppointmentStatus) {
        _uiState.update {
            it.copy(appointmentStatus = status)
        }
        if(uiState.value.appointmentStatus == AppointmentStatus.CANCELLED){
            _uiState.update {
                it.copy(
                    appointmentIsBeingCancelled = true
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    appointmentIsBeingCancelled = false,
                    cancellationReason = ""
                )
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onAppointmentTimeChange(appointmentTime: LocalTime?) {
        _uiState.update {
            it.copy(
                appointmentTime = appointmentTime,
                chosenAppointmentTime = appointmentTime.toString()
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onAssignedGroomerIdChange(assignedGroomerId: UUID?) {
        _uiState.update {
            it.copy(
                assignedGroomerId = assignedGroomerId
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onServiceIdsChange(serviceIds: List<UUID>?) {
        _uiState.update { it ->
            it.copy(
                serviceIds = serviceIds,
                totalDurationMinutes = it.availableServices
                    .filter { service ->
                        serviceIds?.contains(service.serviceId) ?: false
                    }
                    .sumOf { it.durationMinutes }
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onAppointmentDateChange(appointmentDate: LocalDate?) {
        _uiState.update {
            it.copy(
                appointmentDate = appointmentDate,
                chosenAppointmentDate = appointmentDate.toString()
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onNotesChange(notes: String?) {
        _uiState.update {
            it.copy(
                notes = notes
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onCancellationReasonChange(cancellationReason: String){
        _uiState.update {
            it.copy(
                cancellationReason =  cancellationReason
            )
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun onUpdateAppointment(
        onSuccess: () -> Unit,
        onFailure: (String?) -> Unit
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true
                )
            }
            val startDateTime = LocalDateTime.of(
                uiState.value.appointmentDate,
                uiState.value.appointmentTime
            )

            val endDateTime = startDateTime.plusMinutes(
                uiState.value.totalDurationMinutes.toLong()
            )
            try {
                Log.d("UPDATE_APP_DEBUG", "Assigned Groomer: ${uiState.value.assignedGroomerId}")
                when (val result = repository.updateAppointment(
                    UpdateAppointmentRequest(
                        appointmentId = uiState.value.appointmentId,
                        customerId = uiState.value.customerId,
                        petId = uiState.value.petId,
                        assignedGroomerId = uiState.value.assignedGroomerId,
                        serviceIds = uiState.value.serviceIds,
                        appointmentDate = startDateTime.toString(),
                        endDate = endDateTime.toString(),
                        notes = uiState.value.notes,
                        cancellationReason = uiState.value.cancellationReason,
                        appointmentStatus = uiState.value.appointmentStatus,
                        groomerToken = uiState.value.groomerToken
                    )
                )) {
                    is UpdateAppointmentResult.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = ""
                            )
                        }
                        onSuccess()
                    }

                    is UpdateAppointmentResult.Failure -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.error
                            )
                        }
                        Log.e("UPDATE_ERR: ", result.error)
                        onFailure(result.error)
                    }


                }
            } catch (e: Exception) {
                val error = e.message ?: "Unable to update appointment."

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error
                    )
                }
                onFailure(e.message)
            }
        }
    }
}

