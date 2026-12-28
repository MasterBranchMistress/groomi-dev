package com.dev.groomi.user.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.user.dto.change_password.LoggedInPasswordChangeRequest
import com.dev.groomi.user.repository.ChangePasswordResult
import com.dev.groomi.user.repository.UserRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChangePasswordUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val currentPassword: String = "",
    val newPassword: String = "",
    val confirmPassword: String = "",
    val groomerToken: String = "",
    val changePasswordDialogIsOpen: Boolean =  false
)

@HiltViewModel
class ChangePasswordViewModel @Inject constructor(
    private val repository: UserRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChangePasswordUiState())
    val uiState: StateFlow<ChangePasswordUiState> = _uiState.asStateFlow()

    fun onSavePassword() {
        viewModelScope.launch {
            setLoadingState(true)
            when(val result =  repository.changePassword(
                LoggedInPasswordChangeRequest(
                    currentPassword = uiState.value.currentPassword,
                    newPassword = uiState.value.newPassword,
                    confirmPassword = uiState.value.confirmPassword,
                    groomerToken = uiState.value.groomerToken
                )
            )){
                is ChangePasswordResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }
                is ChangePasswordResult.Failure -> {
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

    fun onCurrentPasswordChange(currentPassword: String){
        _uiState.update {
            it.copy(
                currentPassword = currentPassword
            )
        }
    }
    fun onNewPasswordChange(newPassword: String){
        _uiState.update {
            it.copy(
                newPassword = newPassword
            )
        }
    }
    fun onConfirmPasswordChange(confirmPassword: String){
        _uiState.update {
            it.copy(
                confirmPassword = confirmPassword
            )
        }
    }

    fun onOpenChangePasswordDialog(){
        _uiState.update {
            it.copy(
                changePasswordDialogIsOpen = true
            )
        }
    }
    fun onCloseChangePasswordDialog(){
        _uiState.update {
            it.copy(
                changePasswordDialogIsOpen = false
            )
        }
    }


    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

