package com.dev.groomi.appointment.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import com.dev.groomi.appointment.repository.AppointmentRepositoryInterface
import com.dev.groomi.appointment.repository.ReadEmployeeScheduleResult
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.appointment.dto.read.ReadAppointmentResponse
import com.dev.groomi.employees.repository.EmployeeRepositoryInterface
import com.dev.groomi.employees.repository.ReadEmployeeResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ReadEmployeeScheduleUiState(
    val isLoading: Boolean = false,
    val employeeName: String =  "",
    val employeeEmail: String = "",
    val error: String? = "",
    val appointments: List<ReadAppointmentResponse>? = emptyList(),
    val viewScheduleDialogIsOpen: Boolean = false,
    val editAppointmentDialogIsOpen: Boolean =  false,
    val groomerToken: String = ""
)

@HiltViewModel
class ReadEmployeeScheduleViewModel @Inject constructor(
    private val repository: AppointmentRepositoryInterface,
    private val employeeRepository: EmployeeRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReadEmployeeScheduleUiState())
    val uiState: StateFlow<ReadEmployeeScheduleUiState> = _uiState.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun initializeEmployee(employeeId: UUID){
        setLoadingState(true)
        viewModelScope.launch {
            when(val result =  employeeRepository.onReadEmployee(employeeId, uiState.value.groomerToken)){
                is ReadEmployeeResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            employeeName = result.data.data.firstName + " " + result.data.data.lastName,
                            employeeEmail = result.data.data.email
                        )
                    }
                }
                is ReadEmployeeResult.Failure -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error =  result.error
                        )
                    }
                }
            }
        }
    }

    fun onLoadEmployeeSchedule(employeeId: UUID) {
        setLoadingState(true)
        viewModelScope.launch {
            when(val result = repository.readEmployeeSchedule(employeeId)){
                is ReadEmployeeScheduleResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = "",
                            appointments = result.data.data.employeeAppointments

                        )
                    }
                }
                is ReadEmployeeScheduleResult.Failure -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error =  result.error,
                            appointments = emptyList()
                        )
                    }
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onOpenEmployeeScheduleDialog(employeeId: UUID){
        initializeEmployee(employeeId)
        onLoadEmployeeSchedule(employeeId)
        _uiState.update {
            it.copy(
                viewScheduleDialogIsOpen = true
            )
        }
    }
    fun onCloseEmployeeScheduleDialog(){
        _uiState.update {
            it.copy(
                viewScheduleDialogIsOpen = false
            )
        }
    }

    fun onOpenEditAppointmentDialog(){
        _uiState.update{
            it.copy(
                editAppointmentDialogIsOpen = true
            )
        }
    }

    fun onCloseEditAppointmentDialog(){
        _uiState.update{
            it.copy(
                editAppointmentDialogIsOpen = false
            )
        }
    }




    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

