package com.dev.groomi.employees.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.dashboard.dto.LoadUserDashboardResponse
import com.dev.groomi.dashboard.repository.DashboardRepository
import com.dev.groomi.dashboard.repository.DashboardRepositoryInterface
import com.dev.groomi.employees.dto.delete.DeleteEmployeeRequest
import com.dev.groomi.employees.dto.read.ReadEmployeeResponse
import com.dev.groomi.employees.repository.DeleteEmployeeResult
import com.dev.groomi.employees.repository.EmployeeRepositoryInterface
import com.dev.groomi.employees.repository.ReadEmployeeResult
import com.dev.groomi.user.repository.UserRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class DeleteEmployeeUiState(
    val isLoading: Boolean = false,
    val error: String? = "",
    val groomerToken: String = "",
    val loadedMessage: String = "",
    val deleteEmployeeDialogIsOpen: Boolean = false,
    val user: ReadEmployeeResponse? =  null
)

@HiltViewModel
class DeleteEmployeeViewModel @Inject constructor(
    private val repository: EmployeeRepositoryInterface,
    private val employeeRepository: EmployeeRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(DeleteEmployeeUiState())
    val uiState: StateFlow<DeleteEmployeeUiState> = _uiState.asStateFlow()

    fun onLoadUser(userId: UUID){
        setLoadingState(true)
        viewModelScope.launch {
            when(val result =  employeeRepository.onReadEmployee(userId, uiState.value.groomerToken)){
                is ReadEmployeeResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            user = result.data.data
                        )
                    }
                }
                is ReadEmployeeResult.Failure -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = result.error
                        )
                    }
                }
            }
        }
    }

    fun onDeleteEmployee(userId: UUID) {
        setLoadingState(true)
        viewModelScope.launch {
            when(val result =  repository.onDeleteEmployee(
                DeleteEmployeeRequest(userId, uiState.value.groomerToken)
            )){
                is DeleteEmployeeResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = "",
                            loadedMessage = result.data.data.message
                        )
                    }
                }
                is DeleteEmployeeResult.Failure -> {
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

    fun onOpenDeleteEmployeeDialog(){
        _uiState.update {
            it.copy(
                deleteEmployeeDialogIsOpen = true
            )
        }
    }

    fun onCloseDeleteEmployeeDialog(){
        _uiState.update {
            it.copy(
                deleteEmployeeDialogIsOpen = false
            )
        }
    }


    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

