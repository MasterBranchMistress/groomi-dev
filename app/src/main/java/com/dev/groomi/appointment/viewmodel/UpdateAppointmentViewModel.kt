package com.dev.groomi.appointment.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.appointment.dto.read.ReadAppointmentResponse
import com.dev.groomi.appointment.dto.update.UpdateAppointmentRequest
import com.dev.groomi.appointment.repository.AppointmentRepository
import com.dev.groomi.appointment.repository.AppointmentRepositoryInterface
import com.dev.groomi.appointment.repository.ReadAppointmentResult
import com.dev.groomi.appointment.repository.UpdateAppointmentResult
import com.dev.groomi.appointment.ui.components.AppointmentServiceOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.GroomerDropdownOption
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryResponse
import com.dev.groomi.customers.repository.OwnerRepository
import com.dev.groomi.customers.repository.ReadOwnerResult
import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus
import com.dev.groomi.pets.dto.read.ReadPetResponse
import com.dev.groomi.pets.repository.PetRepository
import com.dev.groomi.pets.repository.ReadPetResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime
import java.util.UUID
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
data class UpdateAppointmentUiState(
    val customer: OwnerSummaryResponse? =  null,
    val pet: ReadPetResponse? = null,
    val appointment: ReadAppointmentResponse? =  null,
    val isLoading: Boolean = false,
    val appointmentId: UUID? = null,
    val error: String = "",
    val businessId: UUID? = null,
    val customerId: UUID? = null,
    val petId: UUID? = null,
    val assignedGroomerId: UUID? = null,
    val serviceIds: List<UUID> = emptyList(),
    val chosenAppointmentDate: String = "",
    val appointmentDate: LocalDate? = LocalDate.now(),
    val chosenAppointmentTime: String = "",
    val appointmentTime: LocalTime? = LocalTime.now(),
    val notes: String = "",
    val calculatedEndTime: String = "",
    val availableServices: List<AppointmentServiceOption> = emptyList(),
    val groomerList: List<GroomerDropdownOption> = emptyList(),
    val cancellationReason: String? = "",
    val appointmentStatus: AppointmentStatus = AppointmentStatus.UPCOMING,
    val groomerToken: String = "",
    val totalDurationMinutes: Int = 0


)

@HiltViewModel
class UpdateAppointmentViewModel @Inject constructor(
    private val repository: AppointmentRepositoryInterface,
    private val ownerRepository: OwnerRepository,
    private val petRepository: PetRepository,
    private val appointmentRepository: AppointmentRepository
) : ViewModel() {

    @RequiresApi(Build.VERSION_CODES.O)
    private val _uiState = MutableStateFlow(UpdateAppointmentUiState())

    @RequiresApi(Build.VERSION_CODES.O)
    val uiState: StateFlow<UpdateAppointmentUiState> = _uiState.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun initialize(
        appointmentId: UUID
    ) {
        viewModelScope.launch {
            when (val result = appointmentRepository.readAppointment(
                appointmentId
            )) {
                is ReadAppointmentResult.Success -> {
                    val appointment = result.data.data
                    _uiState.update {
                        it.copy(
                            appointment = appointment,
                            isLoading = false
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

            when (val result = ownerRepository.readPetOwner(
                uiState.value.customerId!!,
                uiState.value.groomerToken
            )) {
                is ReadOwnerResult.Success -> {
                    val owner = result.data.data
                    _uiState.update {
                        it.copy(
                            customer = owner,
                            isLoading = false
                        )
                    }
                }

                is ReadOwnerResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false
                        )
                    }
                }
            }

            when (val result = petRepository.readPet(
                uiState.value.petId
            )) {
                is ReadPetResult.Success -> {
                    val pet = result.data.data
                    _uiState.update {
                        it.copy(
                            pet = pet,
                            isLoading = false
                        )
                    }
                }

                is ReadPetResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false
                        )
                    }
                }
            }
        }

        _uiState.update {
            it.copy(
                appointmentId = appointmentId,
                businessId = uiState.value.appointment?.business?.id ?: UUID.randomUUID(),
                customerId = uiState.value.customer?.id,
                petId = uiState.value.pet?.id,
                assignedGroomerId = it.assignedGroomerId,
                serviceIds = uiState.value.serviceIds,
                chosenAppointmentDate = uiState.value.chosenAppointmentDate,
                appointmentDate = uiState.value.appointmentDate,
                chosenAppointmentTime = uiState.value.chosenAppointmentTime,
                appointmentTime = uiState.value.appointmentTime,
                notes = uiState.value.notes,
                calculatedEndTime = uiState.value.calculatedEndTime,
                totalDurationMinutes = uiState.value.totalDurationMinutes,
                groomerToken = uiState.value.groomerToken
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun onUpdateAppointment(
        onSuccess: () -> Unit,
        onFailure: () -> Unit
    ) {
        _uiState.update {
            it.copy(
                isLoading = true
            )
        }
        try {
            when (val result = repository.updateAppointment(
                UpdateAppointmentRequest(
                    appointmentId = uiState.value.appointmentId,
                    customerId = uiState.value.customerId,
                    petId = uiState.value.petId,
                    assignedGroomerId = uiState.value.assignedGroomerId,
                    serviceIds = uiState.value.serviceIds,
                    appointmentDate = uiState.value.chosenAppointmentDate,
                    endDate = uiState.value.calculatedEndTime,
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
                    onFailure()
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
            onFailure()
        }
    }
}

