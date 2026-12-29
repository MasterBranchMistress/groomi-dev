package com.dev.groomi.employees.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.employees.repository.EmployeeRepositoryInterface
import com.dev.groomi.employees.repository.ReadEmployeeResult
import com.dev.groomi.shared.enums.UserType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ReadEmployeeUiState(
    val isLoading: Boolean = false,
    val groomerToken: String = "",
    val error: String? = "",
    val userId: UUID = UUID.randomUUID(),
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String? = "",
    val photoUrl: String? = "",
    val businessGroupId: UUID = UUID.randomUUID(),
    val businessId: UUID = UUID.randomUUID(),
    val businessGroupName: String = "",
    val businessName: String = "",
    val userType: UserType = UserType.EMPLOYEE
)


@HiltViewModel
class ReadEmployeeViewModel @Inject constructor(
    private val repository: EmployeeRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReadEmployeeUiState())
    val uiState: StateFlow<ReadEmployeeUiState> = _uiState.asStateFlow()

    fun onReadEmployee(userId: UUID) {
        viewModelScope.launch {
            setLoadingState(true)
            when (val result = repository.onReadEmployee(userId, uiState.value.groomerToken)) {
                is ReadEmployeeResult.Success -> {
                    setLoadingState(false)
                    val employee = result.data.data
                    _uiState.update {
                        it.copy(
                            userId = employee.userId,
                            firstName = employee.firstName,
                            lastName = employee.lastName,
                            email = employee.email,
                            phoneNumber = employee.phoneNumber,
                            photoUrl = employee.photoUrl,
                            businessId = employee.businessId,
                            businessGroupId = employee.businessGroupId,
                            businessName = employee.businessName,
                            businessGroupName = employee.businessGroupName,
                            userType = employee.userType,
                            error = ""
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

    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

