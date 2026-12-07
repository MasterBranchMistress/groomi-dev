package com.dev.groomi.services.viewmodel

import android.util.Log
import com.dev.groomi.services.repository.ServiceRepositoryInterface
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.services.dto.read.ReadAllServicesResponse
import com.dev.groomi.services.dto.read.ReadServiceResponse
import com.dev.groomi.services.repository.ReadAllServicesResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ServicesUiState(
    val isLoading: Boolean = false,
    val services: List<ReadServiceResponse> =  emptyList(),
    val error: String = ""
)

@HiltViewModel
class ServicesViewModel @Inject constructor(
    private val repository: ServiceRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(ServicesUiState())
    val uiState: StateFlow<ServicesUiState> = _uiState.asStateFlow()

    fun readAllServices(businessId: UUID) {
        Log.d( "DashboardViewModel", "Business ID received: $businessId" )
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }
            when (val result = repository.readAllServices(businessId)) {
                is ReadAllServicesResult.Success -> {
                    Log.d( "DashboardViewModel", "Services received: ${result.data.data.services}" )
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            services = result.data.data.services,
                            error = ""
                        )
                    }
                }

                is ReadAllServicesResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.error
                        )
                    }
                }
            }
        }
    }
}

