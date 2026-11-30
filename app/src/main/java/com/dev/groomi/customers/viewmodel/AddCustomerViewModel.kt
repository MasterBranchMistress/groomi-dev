package com.dev.groomi.customers.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.customers.repository.AddCustomerResult
import com.dev.groomi.customers.repository.OwnerRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AddCustomerUiState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val photoUrl: String = "",
    val isLoading: Boolean = false,
    val error: String = ""
)

@HiltViewModel
class AddCustomerViewModel @Inject constructor(
    private val repository: OwnerRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddCustomerUiState())
    val uiState: StateFlow<AddCustomerUiState> = _uiState.asStateFlow()

    fun onFirstNameChange(firstName: String) {
        _uiState.update {
            it.copy(firstName = firstName,
                error = "")
        }
    }
    fun onLastNameChange(lastName: String) {
        _uiState.update {
            it.copy(lastName = lastName,
                error = "")
        }
    }
    fun onEmailChange(email: String) {
        _uiState.update {
            it.copy(email = email,
                error = "")
        }
    }
    fun onPhoneNumberChange(phoneNumber: String) {
        _uiState.update {
            it.copy(phoneNumber = phoneNumber,
                error = "")
        }
    }
    fun onPhotoUrlChange(photoUrl: String?) {
        _uiState.update {
            it.copy(photoUrl = photoUrl ?:
            "https://images.unsplash.com/vector-1766996683718-48b622d11a2d?q=80&w=880&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                error = "")
        }
    }
    fun addCustomer(
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            try {
                when (val result = repository.addPetOwner(
                    uiState.value.firstName,
                    uiState.value.lastName,
                    uiState.value.email,
                    uiState.value.phoneNumber,
                    uiState.value.photoUrl
                )) {
                    is AddCustomerResult.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                firstName = "",
                                lastName = "",
                                email = "",
                                phoneNumber = "",
                                photoUrl = "",
                                error = ""
                            )
                        }
                        onSuccess()
                    }

                    is AddCustomerResult.Failure -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.error
                            )
                        }
                        onFailure(result.error)
                    }
                }
            } catch (e: Exception) {
                val error = e.message ?: "Unable to add customer."

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error
                    )
                }
                onFailure(error)
            }
        }
    }
    }



