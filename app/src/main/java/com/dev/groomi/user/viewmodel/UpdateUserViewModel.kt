package com.dev.groomi.feature.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.dashboard.dto.LoadUserDashboardResponse
import com.dev.groomi.dashboard.repository.DashboardRepository
import com.dev.groomi.dashboard.repository.LoadUserDashboardResult
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.shared.enums.UserType
import com.dev.groomi.user.dto.update.UpdateUserRequest
import com.dev.groomi.user.repository.UpdateUserResult
import com.dev.groomi.user.repository.UserRepository
import com.dev.groomi.user.repository.UserRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class UpdateUserUiState(
    val isLoading: Boolean = false,
    val userId: UUID = UUID.randomUUID(),
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String? = "",
    val photoUrl: String? = "",
    val error: String? = "",
    val groomerToken: String? = "",
    val updateUserDialogIsOpen: Boolean =  false
)

@HiltViewModel
class UpdateUserViewModel @Inject constructor(
    private val repository: UserRepositoryInterface,
    private val dashboardRepository: DashboardRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(UpdateUserUiState())
    private val _dashboardUiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<UpdateUserUiState> = _uiState.asStateFlow()
    val dashboardUiState: StateFlow<DashboardUiState> = _dashboardUiState.asStateFlow()

    fun onUpdateUser() {
        viewModelScope.launch {
            setLoadingState(true)
            when(val result = repository.updateUser(UpdateUserRequest(
                userId = dashboardUiState.value.userId,
                firstName = uiState.value.firstName,
                lastName = uiState.value.lastName,
                email = uiState.value.email,
                phoneNumber = uiState.value.phoneNumber,
                photoUrl = uiState.value.photoUrl,
                groomerToken = uiState.value.groomerToken
            ))){
                is UpdateUserResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }
                is UpdateUserResult.Failure -> {
                    setLoadingState(false)
                    _uiState.update{
                        it.copy(
                            error = result.error
                        )
                    }
                }
            }
        }
    }

    fun initializeSelf(){
        viewModelScope.launch {
            setLoadingState(true)
            when(val result =  dashboardRepository.loadUserDashboard()){
                is LoadUserDashboardResult.Success -> {
                    setLoadingState(false)
                    val user = result.data.data
                    _uiState.update {
                        it.copy(
                            userId = user.userId,
                            firstName = user.firstName,
                            lastName = user.lastName,
                            email = user.email,
                            phoneNumber = user.phoneNumber,
                            photoUrl = user.photoUrl,
                            error = ""
                        )
                    }
                }
                is LoadUserDashboardResult.Failure -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = result.message
                        )
                    }
                }
            }
        }
    }

    fun onFirstNameChange(firstName: String){
        _uiState.update {
            it.copy(
                firstName = firstName
            )
        }
    }
    fun onLastNameChange(lastName: String){
        _uiState.update {
            it.copy(
                lastName = lastName
            )
        }
    }
    fun onEmailChange(email: String){
        _uiState.update {
            it.copy(
                email = email
            )
        }
    }
    fun onPhoneNumberChange(phoneNumber: String?){
        _uiState.update {
            it.copy(
                phoneNumber = phoneNumber
            )
        }
    }

    fun onPhotoUrlChange(photoUrl: String?){
        _uiState.update {
            it.copy(
                photoUrl = photoUrl
            )
        }
    }

     fun onOpenUpdateUserDialog(){
        _uiState.update {
            it.copy(
                updateUserDialogIsOpen = true
            )
        }
    }

     fun onCloseUpdateUserDialog(){
        _uiState.update {
            it.copy(
                updateUserDialogIsOpen = false
            )
        }
    }
    fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

