package com.dev.groomi.services.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.services.dto.read.ReadServiceResponse
import com.dev.groomi.services.repository.ServiceRepositoryInterface
import com.dev.groomi.services.repository.UpdateServiceResult
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class UpdateServiceUiState(
    val serviceId: UUID? = null,
    val name: String = "",
    val description: String = "",
    val price: String = "20",
    val duration: String = "30",
    val isActive: Boolean = true,
    val error: String = "",
    val isLoading: Boolean = false
)

@HiltViewModel
class UpdateServiceViewModel @Inject constructor(
    private val repository: ServiceRepositoryInterface
) : ViewModel() {
    private val _serviceUiState =  MutableStateFlow(ServiceUiState())
    val serviceUiState: StateFlow<ServiceUiState> =  _serviceUiState.asStateFlow()
    private val _uiState = MutableStateFlow(UpdateServiceUiState())
    val uiState: StateFlow<UpdateServiceUiState> = _uiState.asStateFlow()

    fun onServiceNameChange(name: String) {
        _uiState.update {
            it.copy(
                name = name,
                error = ""
            )
        }
    }

    fun onServiceDescriptionChange(description: String) {
        _uiState.update {
            it.copy(
                description = description
            )
        }
    }

    fun onServicePriceChange(price: String) {
        _uiState.update {
            it.copy(
                price = price,
            )
        }
    }

    fun onServiceDurationChange(duration: String) {
        _uiState.update {
            it.copy(
                duration = duration,
            )
        }
    }

    fun onServiceIsActiveChange(isActive: Boolean) {
        _uiState.update {
            it.copy(
                isActive = isActive
            )
        }
    }

    fun resetForm(){
        _uiState.update {
            it.copy(
                name = "",
                description = "",
                price = "",
                duration = "",
                isActive = true
            )
        }
    }

    fun initialize(service: ReadServiceResponse){
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    serviceId = service.serviceId,
                    name = service.name,
                    description = service.description,
                    price = service.price.toString(),
                    duration = service.duration.toString(),
                    isActive = service.isActive
                )
            }
        }
    }
    fun updateService(serviceId: UUID, onSuccess: () -> Unit, onFailure: () -> Unit) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }
            when (val result = repository.updateService(
                serviceId = serviceId,
                uiState.value.name,
                uiState.value.description,
                uiState.value.price,
                uiState.value.duration,
                uiState.value.isActive
            )) {
                is UpdateServiceResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = ""
                        )
                    }
                    onSuccess()
                }

                is UpdateServiceResult.Failure -> {
                    Log.d("GROOMI_SAVE_RESULT: ", result.error)
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.error
                        )
                    }
                    onFailure()
                }
            }
        }
    }
}

