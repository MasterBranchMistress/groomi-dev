package com.dev.groomi.appointment.viewmodel

import android.os.Build
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import android.util.Log
import androidx.annotation.RequiresApi
import com.dev.groomi.appointment.dto.read.ReadAppointmentResponse
import com.dev.groomi.appointment.repository.AppointmentRepository
import com.dev.groomi.appointment.repository.AppointmentRepositoryInterface
import com.dev.groomi.appointment.repository.ReadAllAppointmentsResult
import com.dev.groomi.customers.repository.OwnerRepository
import com.dev.groomi.dashboard.repository.DashboardRepository
import com.dev.groomi.pets.repository.PetRepository
import com.dev.groomi.shared.utils.toDisplayDate
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID
import javax.inject.Inject

data class AppointmentsUiState(
    val isLoading: Boolean = false,
    val assignedGroomerId: UUID? =  null,
    val businessId: UUID = UUID.randomUUID(),
    val appointments: List<ReadAppointmentResponse> = emptyList(),
    val addAppointmentDialogIsOpen: Boolean =  false,
    val updateAppointmentDialogIsOpen: Boolean =  false,
    val error: String = "",
    val searchQuery: String = "",
    val selectedFilter: String = "All"
)

@HiltViewModel
class AppointmentsViewModel @Inject constructor(
    private val repository: AppointmentRepositoryInterface,
) : ViewModel() {

    private val _appointmentsUiState = MutableStateFlow(AppointmentsUiState())
    val appointmentsUiState: StateFlow<AppointmentsUiState> =
        _appointmentsUiState.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    private val _createAppointmentUiState = MutableStateFlow(CreateAppointmentUiState())


    fun readAllAppointments(
        businessId: UUID?,
    ) {
        viewModelScope.launch {
            _appointmentsUiState.update {
                it.copy(isLoading = true, error = "")
            }

            try {
                Log.d("GROOMI_BUSINESS_ID", "business id for appointment: $businessId")

                when (val result = repository.readAllAppointments(
                    businessId = businessId,
                )) {
                    is ReadAllAppointmentsResult.Success -> {
                        Log.d(
                            "GROOMI_APPOINTMENTS",
                            "Response: ${result.data.data.appointments}"
                        )

                        _appointmentsUiState.update {
                            it.copy(
                                isLoading = false,
                                appointments = result.data.data.appointments,
                                error = ""
                            )
                        }
                    }

                    is ReadAllAppointmentsResult.Failure -> {
                        _appointmentsUiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.error
                            )
                        }
                    }
                }
            } catch (error: Exception) {
                Log.e(
                    "GROOMI_APPOINTMENTS",
                    "Failed to load appointments",
                    error
                )
                _appointmentsUiState.update {
                    it.copy(
                        isLoading = false,
                    )
                }
            }
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun openAddAppointmentDialog(petId: UUID?) {
        _appointmentsUiState.update {
            it.copy(addAppointmentDialogIsOpen = true)
        }

        _createAppointmentUiState.update {
            it.copy(petId = petId)
        }
    }
    fun closeAppointmentDialog(){
        _appointmentsUiState.update {
            it.copy(
                addAppointmentDialogIsOpen = false
            )
        }
    }
    fun onSearchQueryChange(searchQuery: String){
        _appointmentsUiState.update {
            it.copy(
                searchQuery =  searchQuery
            )
        }
    }
        fun onOpenUpdateDialog(){
        _appointmentsUiState.update {
            it.copy(
                updateAppointmentDialogIsOpen = true
            )
        }
            Log.e("UPDATE_APPOINTMENT", appointmentsUiState.value.updateAppointmentDialogIsOpen.toString())
    }
    fun onCloseUpdateDialog(){
        _appointmentsUiState.update {
            it.copy(
                updateAppointmentDialogIsOpen = false
            )
        }
    }




    @RequiresApi(Build.VERSION_CODES.O)
    fun onSelectFilterChange(selectedFilter: String) {
        _appointmentsUiState.update {
            it.copy(
                selectedFilter = selectedFilter
            )
        }
    }

}
