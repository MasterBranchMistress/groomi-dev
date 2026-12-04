package com.dev.groomi.customers.viewmodel

import android.net.Uri
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryResponse
import com.dev.groomi.customers.repository.OwnerRepositoryInterface
import com.dev.groomi.customers.repository.UpdateCustomerResult
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class UpdateCustomerUiState(
    val customer: OwnerSummaryUiState? = null,
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val photoUrl: String = "",
    val originalPhoto: String = "",
    val isLoading: Boolean = false,
    val error: String = ""
)

@HiltViewModel
class UpdateCustomerViewModel @Inject constructor(
    private val repository: OwnerRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(UpdateCustomerUiState())
    val uiState: StateFlow<UpdateCustomerUiState> = _uiState.asStateFlow()

    fun initialize(customer: OwnerSummaryUiState) {
        _uiState.update {
            it.copy(
                customer = customer,
                firstName = customer.ownerFirstName,
                lastName = customer.ownerLastName,
                email = customer.ownerEmail,
                phoneNumber = customer.ownerPhoneNumber,
                photoUrl = "",
                originalPhoto = customer.ownerPhotoUrl,
                error = ""
            )
        }
    }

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
            it.copy(
                photoUrl = photoUrl.toString(),
                originalPhoto = photoUrl.toString(),
                error = ""
            )
        }
    }

    fun resetForm() {
        val customer = _uiState.value.customer ?: return

        initialize(customer)
    }
    fun updateCustomer(
        customerId: UUID,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            val state = _uiState.value

            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            try {
                when (
                    val result = repository.updatePetOwner(
                        customerId = customerId,
                        firstName = state.firstName.trim(),
                        lastName = state.lastName.trim(),
                        email = state.email.trim(),
                        phoneNumber = state.phoneNumber.trim(),
                        originalPhoto = state.originalPhoto,
                        photoUrl = state.photoUrl.toUri(),
                    )
                ) {
                    is UpdateCustomerResult.Success -> {
                        _uiState.update {
                            it.copy(isLoading = false, error = "")
                        }
                        onSuccess()
                    }

                    is UpdateCustomerResult.Failure -> {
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
                val error = e.message ?: "Unable to update customer."

                _uiState.update {
                    it.copy(isLoading = false, error = error)
                }

                onFailure(error)
            }
        }
    }
}



