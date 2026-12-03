package com.dev.groomi.customers.viewmodel

import android.net.Uri
import com.dev.groomi.customers.repository.OwnerRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryResponse
import com.dev.groomi.customers.repository.DeleteCustomerResult
import com.dev.groomi.customers.repository.ReadAllOwnersResult
import com.dev.groomi.customers.repository.ReadOwnerResult
import com.dev.groomi.customers.repository.UpdateCustomerResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class OwnerSummaryUiState(
    val ownerId: UUID? = null,
    val groomerToken: String = "",
    val isLoading: Boolean = false,
    val ownerFirstName: String = "",
    val ownerLastName: String = "",
    val ownerPhoneNumber: String = "",
    val ownerEmail: String = "",
    val ownerPhotoUrl: String = "",
    val error: String = "",
    val confirmDeleteModalOpen: Boolean = false,
    val updateCustomerModalOpen: Boolean =  false
)

@HiltViewModel
class OwnerSummaryViewModel @Inject constructor(
    private val repository: OwnerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OwnerSummaryUiState())
    val uiState: StateFlow<OwnerSummaryUiState> = _uiState.asStateFlow()

    fun loadPetOwnerInformation(customerId: UUID) {
        viewModelScope.launch {
            when (val result = repository.readPetOwner(customerId, uiState.value.groomerToken)) {
                is ReadOwnerResult.Success -> {
                    val owner = result.data.data
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            ownerFirstName = owner.firstName,
                            ownerLastName = owner.lastName,
                            ownerEmail = owner.email,
                            ownerPhoneNumber = owner.phoneNumber,
                            ownerPhotoUrl = owner.photoUrl,
                            error = ""
                        )
                    }
                }

                is ReadOwnerResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }

    fun deleteCustomer(
        customerId: UUID?,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            try {
                when (val result = repository.deletePetOwner(
                    customerId
                )) {
                    is DeleteCustomerResult.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = ""
                            )
                        }
                        onSuccess()
                    }

                    is DeleteCustomerResult.Failure -> {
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
                val error = e.message ?: "Unable to delete customer."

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



    fun openDeleteCustomerModal() {
        _uiState.update {
            it.copy(
                confirmDeleteModalOpen =
                    true
            )
        }
    }

    fun dismissDeleteCustomerModal(){
        _uiState.update {
            it.copy(confirmDeleteModalOpen = false)
        }
    }

    fun updateCustomer(
        customerId: UUID,
        firstName: String,
        lastName: String,
        email: String,
        phoneNumber: String,
        photoUrl: Uri,
        originalPhoto: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            try {
                when (val result = repository.updatePetOwner(
                    customerId,
                    firstName,
                    lastName,
                    email,
                    phoneNumber,
                    photoUrl,
                    originalPhoto
                )) {
                    is UpdateCustomerResult.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = ""
                            )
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
                    it.copy(
                        isLoading = false,
                        error = error
                    )
                }

                onFailure(error)
            }
        }
    }

    fun openUpdateCustomerModal() {
        _uiState.update {
            it.copy(
                updateCustomerModalOpen =
                    true
            )
        }
    }

    fun dismissUpdateCustomerModal(){
        _uiState.update {
            it.copy(updateCustomerModalOpen = false)
        }
    }




}

