package com.dev.groomi.employees.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.business.repository.BusinessRepository
import com.dev.groomi.business.repository.BusinessRepositoryInterface
import com.dev.groomi.business.repository.ReadAllBusinessesResult
import com.dev.groomi.dashboard.dto.LoadUserDashboardResponse
import com.dev.groomi.dashboard.repository.DashboardRepository
import com.dev.groomi.dashboard.repository.DashboardRepositoryInterface
import com.dev.groomi.dashboard.repository.LoadUserDashboardResult
import com.dev.groomi.employees.dto.dropdown.BusinessDropdownOption
import com.dev.groomi.employees.dto.read.ReadEmployeeResponse
import com.dev.groomi.employees.dto.update.UpdateEmployeeRequest
import com.dev.groomi.employees.repository.EmployeeRepositoryInterface
import com.dev.groomi.employees.repository.ReadEmployeeResult
import com.dev.groomi.employees.repository.UpdateEmployeeResult
import com.dev.groomi.shared.enums.UserType
import com.dev.groomi.user.repository.UserRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class UpdateEmployeeUiState(
    val isLoading: Boolean = false,
    val employeeId: UUID =  UUID.randomUUID(),
    val employee: ReadEmployeeResponse? = null,
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String? = "",
    val businessId: UUID = UUID.randomUUID(),
    val userType: UserType = UserType.EMPLOYEE,
    val groomerToken: String = "",
    val businessList: List<BusinessDropdownOption> = emptyList(),
    val error: String? = "",
    val updateEmployeeDialogIsOpen: Boolean = false
)

@HiltViewModel
class UpdateEmployeeViewModel @Inject constructor(
    private val repository: EmployeeRepositoryInterface,
    private val businessRepository: BusinessRepositoryInterface,
    private  val dashboardRepository: DashboardRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(UpdateEmployeeUiState())
    val uiState: StateFlow<UpdateEmployeeUiState> = _uiState.asStateFlow()

    fun onLoadUserInfo(userId: UUID){
        viewModelScope.launch {
            when(val result =  repository.onReadEmployee(userId, uiState.value.groomerToken)){
                is ReadEmployeeResult.Success -> {
                    val employee = result.data.data
                    _uiState.update {
                        it.copy(
                            employee = employee,
                            employeeId = employee.userId,
                            firstName = employee.firstName,
                            lastName = employee.lastName,
                            email = employee.email,
                            phoneNumber = employee.phoneNumber,
                            businessId = employee.businessId,
                            userType = employee.userType
                        )
                    }
                }
                is ReadEmployeeResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            error =  result.error,
                            employee = null
                        )
                    }
                }
            }
        }
    }

    fun onLoadBusinesses(businessGroupId: UUID){
        viewModelScope.launch {
            when(val result =  businessRepository.readAllBusinesses(businessGroupId)){
                is ReadAllBusinessesResult.Success -> {
                    _uiState.update {
                        it.copy(
                            businessList = result.data.data.businesses.map {
                                business ->
                                BusinessDropdownOption(
                                    businessName = business.name,
                                    businessLogo = business.businessLogo,
                                    id = business.id
                                )
                            }
                        )
                    }
                }
                is ReadAllBusinessesResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            error = result.error,
                            businessList = emptyList()
                        )
                    }
                }
            }
        }
    }

    fun onUpdateEmployee(businessId: UUID) {
        setLoadingState(true)
        viewModelScope.launch {
            when(val result = repository.onUpdateEmployee(
                UpdateEmployeeRequest(
                    uiState.value.employeeId,
                    uiState.value.firstName,
                    uiState.value.lastName,
                    uiState.value.email,
                    uiState.value.phoneNumber,
                    uiState.value.businessId,
                    uiState.value.userType,
                    uiState.value.groomerToken
                )
            )){
                is UpdateEmployeeResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }
                is UpdateEmployeeResult.Failure -> {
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

    fun onUpdateEmployeeFirstNameChange(firstName: String){
        _uiState.update {
            it.copy(
                firstName = firstName
            )
        }
    }

    fun onUpdateEmployeeLastNameChange(lastName: String){
        _uiState.update {
            it.copy(
                lastName = lastName
            )
        }
    }

    fun onUpdateEmployeeEmailChange(email: String){
        _uiState.update {
            it.copy(
                email = email
            )
        }
    }

    fun onUpdateEmployeePhoneNumberChange(phoneNumber: String?){
        _uiState.update {
            it.copy(
                phoneNumber = phoneNumber
            )
        }
    }

    fun onUpdateEmployeeBusinessIdChange(businessId: UUID){
        _uiState.update {
            it.copy(
                businessId = businessId
            )
        }
    }
    fun onUpdateEmployeeUserTypeChange(userType: UserType){
        _uiState.update {
            it.copy(
                userType = userType
            )
        }
    }

    fun onOpenUpdateEmployeeDialog(){
        _uiState.update {
            it.copy(
                updateEmployeeDialogIsOpen = true
            )
        }
    }
    fun onCloseUpdateEmployeeDialog(){
        _uiState.update {
            it.copy(
                updateEmployeeDialogIsOpen = false
            )
        }
    }

    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

