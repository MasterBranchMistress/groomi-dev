package com.dev.groomi.business.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.business.dto.dropdown.GroomerDropdownOption
import com.dev.groomi.business.repository.BusinessRepositoryInterface
import com.dev.groomi.business.repository.ReadBusinessResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class BusinessUiState(
    val isLoading: Boolean = false,
    val businessId: UUID = UUID.randomUUID(),
    val businessLogo: String? = "",
    val name: String = "",
    val email: String = "",
    val phoneNumber: String? = "",
    val addressLine1: String? = "",
    val addressLine2: String? = "",
    val city: String? = "",
    val state: String? = "",
    val country: String? = "",
    val error: String? = "",
    val memberList: List<GroomerDropdownOption> =  emptyList()
)

@HiltViewModel
class ReadBusinessViewModel @Inject constructor(
    private val repository: BusinessRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(BusinessUiState())
    val uiState: StateFlow<BusinessUiState> = _uiState.asStateFlow()

    fun onLoadBusiness(businessId: UUID) {
        setLoadingState(true)
        viewModelScope.launch {
            when (val result = repository.readBusiness(businessId = businessId)) {
                is ReadBusinessResult.Success -> {
                    setLoadingState(false)
                    val business = result.data.data
                    _uiState.update {
                        it.copy(
                            name = business.name,
                            businessLogo = business.businessLogo,
                            businessId = businessId,
                            email = business.email,
                            phoneNumber = business.phoneNumber,
                            addressLine1 = business.addressLine1,
                            addressLine2 = business.addressLine2,
                            city = business.city,
                            state = business.state,
                            country = business.country,
                            memberList = business.memberList,
                            error = ""
                        )
                    }
                }

                is ReadBusinessResult.Failure -> {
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

}

