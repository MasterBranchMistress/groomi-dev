package com.dev.groomi.business.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.business.dto.create.CreateBusinessRequest
import com.dev.groomi.business.repository.BusinessRepositoryInterface
import com.dev.groomi.business.repository.CreateBusinessResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class CreateBusinessUiState(
    val isLoading: Boolean = false,
    val businessGroupId: UUID = UUID.randomUUID(),
    val name: String = "",
    val email: String = "",
    val phoneNumber: String? = "",
    val addressLine1: String? = "",
    val addressLine2: String? = "",
    val city: String? = "",
    val postalCode: String? = "",
    val state: String? = "",
    val country: String? = "",
    val businessLogo: String? = "",
    val groomerToken: String = "",
    val createBusinessDialogIsOpen: Boolean =  false,
    val error: String? = ""
)

@HiltViewModel
class CreateBusinessViewModel @Inject constructor(
    private val repository: BusinessRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateBusinessUiState())
    val uiState: StateFlow<CreateBusinessUiState> = _uiState.asStateFlow()

    fun onCreateBusiness() {
        setLoadingState(true)
        viewModelScope.launch {
            when (val result = repository.createBusiness(
                CreateBusinessRequest(
                    businessGroupId = uiState.value.businessGroupId,
                    name = uiState.value.name,
                    email = uiState.value.email,
                    phoneNumber = uiState.value.phoneNumber,
                    addressLine1 = uiState.value.addressLine1,
                    addressLine2 = uiState.value.addressLine2,
                    city = uiState.value.city,
                    postalCode = uiState.value.postalCode,
                    country = uiState.value.country,
                    businessLogo = uiState.value.businessLogo,
                    groomerToken = uiState.value.groomerToken,
                    state = uiState.value.state,
                )
            )) {
                is CreateBusinessResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }

                is CreateBusinessResult.Failure -> {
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


    fun onNameChange(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value) }
    }

    fun onPhoneNumberChange(value: String?) {
        _uiState.update { it.copy(phoneNumber = value) }
    }

    fun onAddressLine1Change(value: String?) {
        _uiState.update { it.copy(addressLine1 = value) }
    }

    fun onAddressLine2Change(value: String?) {
        _uiState.update { it.copy(addressLine2 = value) }
    }

    fun onCityChange(value: String?) {
        _uiState.update { it.copy(city = value) }
    }

    fun onStateChange(value: String?) {
        _uiState.update { it.copy(state = value) }
    }

    fun onPostalCodeChange(value: String?) {
        _uiState.update { it.copy(postalCode = value) }
    }

    fun onCountryChange(value: String?) {
        _uiState.update { it.copy(country = value) }
    }

    fun onBusinessLogoChange(value: String?) {
        _uiState.update { it.copy(businessLogo = value) }
    }

    fun onOpenCreateBusinessDialog(){
        _uiState.update {
            it.copy(
                createBusinessDialogIsOpen = true
            )
        }
    }
    fun onCloseCreateBusinessDialog(){
        _uiState.update {
            it.copy(
                createBusinessDialogIsOpen = false
            )
        }
    }


}



