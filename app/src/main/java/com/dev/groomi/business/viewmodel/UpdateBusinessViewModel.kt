package com.dev.groomi.business.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.business.dto.update.UpdateBusinessRequest
import com.dev.groomi.business.repository.BusinessRepositoryInterface
import com.dev.groomi.business.repository.ReadBusinessResult
import com.dev.groomi.business.repository.UpdateBusinessResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class UpdateBusinessUiState(
    val isLoading: Boolean = false,
    val businessGroupId: UUID = UUID.randomUUID(),
    val businessId: UUID = UUID.randomUUID(),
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
    val updateBusinessDialogIsOpen: Boolean = false,
    val error: String? = ""
)

@HiltViewModel
class UpdateBusinessViewModel @Inject constructor(
    private val repository: BusinessRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(UpdateBusinessUiState())
    val uiState: StateFlow<UpdateBusinessUiState> = _uiState.asStateFlow()

    fun onUpdateBusiness() {
        setLoadingState(true)
        viewModelScope.launch {
            when (val result = repository.updateBusiness(
                UpdateBusinessRequest(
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
                    businessId = uiState.value.businessId,
                    state = uiState.value.state,
                )
            )) {
                is UpdateBusinessResult.Success -> {
                    setLoadingState(false)
                    _uiState.update {
                        it.copy(
                            error = ""
                        )
                    }
                }

                is UpdateBusinessResult.Failure -> {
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

    fun initialize(businessId: UUID){
        setLoadingState(true)
        viewModelScope.launch {
            when(val result = repository.readBusiness(businessId)){
                is ReadBusinessResult.Success -> {
                    setLoadingState(false)
                    val business =  result.data.data
                    _uiState.update {
                        it.copy(
                            businessId =  business.id,
                            businessGroupId = business.businessGroupId,
                            name = business.name,
                            email = business.email,
                            phoneNumber = business.phoneNumber,
                            addressLine1 = business.addressLine1,
                            addressLine2 = business.addressLine2,
                            city = business.city,
                            postalCode = business.postalCode,
                            state = business.state,
                            country = business.country,
                            businessLogo = business.businessLogo,
                            groomerToken = uiState.value.groomerToken
                        )
                    }
                }
                is ReadBusinessResult.Failure -> {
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

    private fun setLoadingState(isLoading: Boolean) {
        _uiState.update {
            it.copy(isLoading = isLoading)
        }
    }


    fun onUpdateBusinessNameChange(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun onUpdateBusinessEmailChange(value: String) {
        _uiState.update { it.copy(email = value) }
    }

    fun onUpdateBusinessPhoneNumberChange(value: String?) {
        _uiState.update { it.copy(phoneNumber = value) }
    }

    fun onUpdateBusinessAddressLine1Change(value: String?) {
        _uiState.update { it.copy(addressLine1 = value) }
    }

    fun onUpdateBusinessAddressLine2Change(value: String?) {
        _uiState.update { it.copy(addressLine2 = value) }
    }

    fun onUpdateBusinessCityChange(value: String?) {
        _uiState.update { it.copy(city = value) }
    }

    fun onUpdateBusinessStateChange(value: String?) {
        _uiState.update { it.copy(state = value) }
    }

    fun onUpdateBusinessPostalCodeChange(value: String?) {
        _uiState.update { it.copy(postalCode = value) }
    }

    fun onUpdateBusinessCountryChange(value: String?) {
        _uiState.update { it.copy(country = value) }
    }

    fun onUpdateBusinessBusinessLogoChange(value: String?) {
        _uiState.update { it.copy(businessLogo = value) }
    }

    fun onOpenUpdateBusinessDialog(){
        _uiState.update {
            it.copy(
                updateBusinessDialogIsOpen = true
            )
        }
    }
    fun onCloseUpdateBusinessDialog(){
        _uiState.update {
            it.copy(
                updateBusinessDialogIsOpen = false
            )
        }
    }
}



