package com.dev.groomi.auth.viewmodel

import com.dev.groomi.auth.repository.account_deletion.AccountDeletionRepositoryInterface
import com.dev.groomi.auth.repository.account_deletion.DeleteAccountResult
import java.util.UUID
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DeleteAccountUiState(
    val isLoading: Boolean = false,
    val deleteAccountDialogIsOpen: Boolean = false,
    val error: String? =  "",
)

@HiltViewModel
class DeleteAccountViewModel @Inject constructor(
    private val repository: AccountDeletionRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(DeleteAccountUiState())
    val uiState: StateFlow<DeleteAccountUiState> = _uiState.asStateFlow()

    fun onDeleteAccount(groomerId: UUID) {
        viewModelScope.launch {
            setLoadingState(true)
            when(val result =  repository.deleteAccount(groomerId)){
                is DeleteAccountResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }
                is DeleteAccountResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            error =  result.error
                        )
                    }
                }
            }
        }
    }

    fun onOpenDeleteAccountDialog(){
        _uiState.update {
            it.copy(
                deleteAccountDialogIsOpen = true
            )
        }
    }
    fun onCloseDeleteAccountDialog(){
        _uiState.update {
            it.copy(
                deleteAccountDialogIsOpen = false
            )
        }
    }
    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }
}

