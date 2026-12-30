package com.dev.groomi.employees.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.business.repository.BusinessRepository
import com.dev.groomi.business.repository.ReadAllBusinessesResult
import com.dev.groomi.employees.dto.create.CreateEmployeeRequest
import com.dev.groomi.employees.dto.dropdown.BusinessDropdownOption
import com.dev.groomi.employees.repository.CreateEmployeeResult
import com.dev.groomi.employees.repository.EmployeeRepositoryInterface
import com.dev.groomi.shared.enums.UserType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class CreateEmployeeUiState(
    val isLoading: Boolean = false,
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String? = "",
    val photoUrl: String? = "",
    val businessId: UUID = UUID.randomUUID(),
    val userType: UserType = UserType.EMPLOYEE,
    val groomerToken: String = "",
    val businessList: List<BusinessDropdownOption> =  emptyList(),
    val error: String? = "",
    val createEmployeeDialogIsOpen: Boolean =  false
)

@HiltViewModel
class CreateEmployeeViewModel @Inject constructor(
    private val repository: EmployeeRepositoryInterface,
    private val businessRepository: BusinessRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateEmployeeUiState())
    val uiState: StateFlow<CreateEmployeeUiState> = _uiState.asStateFlow()

    fun onCreateEmployee(businessId: UUID) {
    setLoadingState(true)
        viewModelScope.launch {
            when(val result = repository.onCreateEmployee(CreateEmployeeRequest(
                uiState.value.firstName,
                uiState.value.lastName,
                uiState.value.email,
                uiState.value.phoneNumber,
                uiState.value.photoUrl,
                businessId,
                uiState.value.userType,
                uiState.value.groomerToken
            ))){
                is CreateEmployeeResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error =  ""
                        )
                    }
                }
                is CreateEmployeeResult.Failure -> {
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

    fun onCreateEmployeeFirstNameChange(firstName: String){
        _uiState.update {
            it.copy(
                firstName = firstName
            )
        }
    }

    fun onCreateEmployeeLastNameChange(lastName: String){
        _uiState.update {
            it.copy(
                lastName = lastName
            )
        }
    }

    fun onCreateEmployeeEmailChange(email: String){
        _uiState.update {
            it.copy(
                email = email
            )
        }
    }

    fun onCreateEmployeePhoneNumberChange(phoneNumber: String?){
        _uiState.update {
            it.copy(
                phoneNumber = phoneNumber
            )
        }
    }

    fun onCreateEmployeePhotoUrlChange(photoUrl: String?){
        _uiState.update {
            it.copy(
                photoUrl = photoUrl
            )
        }
    }

    fun onCreateEmployeeBusinessIdChange(businessId: UUID){
        _uiState.update {
            it.copy(
                businessId = businessId
            )
        }
    }
    fun onCreateEmployeeUserTypeChange(userType: UserType){
        _uiState.update {
            it.copy(
                userType = userType
            )
        }
    }

    fun onOpenCreateEmployeeDialog(){
        _uiState.update {
            it.copy(
                createEmployeeDialogIsOpen =  true
            )
        }
    }
    fun onCloseCreateEmployeeDialog(){
        _uiState.update {
            it.copy(
                createEmployeeDialogIsOpen = false
            )
        }
    }

    fun onResetCreateEmployeeForm(){
        CreateEmployeeUiState()
    }














    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

