package com.dev.groomi.services.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.services.dto.create.CreateServiceResponse
import com.dev.groomi.services.repository.CreateServiceResult
import com.dev.groomi.services.repository.ServiceRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.math.BigDecimal
import java.util.UUID
import kotlin.time.Duration

data class AddServiceUiState(
    val name: String = "",
    val description: String = "",
    val price: String = "20",
    val duration: String = "30",
    val isActive: Boolean = true,
    val error: String = "",
    val isLoading: Boolean = false
)

@HiltViewModel
class AddServiceViewModel @Inject constructor(
    private val repository: ServiceRepositoryInterface
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddServiceUiState())
    val uiState: StateFlow<AddServiceUiState> = _uiState.asStateFlow()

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

    fun createService(businessId: UUID, onSuccess: () -> Unit, onFailure: () -> Unit) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }
            when (val result = repository.createService(
                businessId = businessId,
                uiState.value.name,
                uiState.value.description,
                uiState.value.price,
                uiState.value.duration,
                uiState.value.isActive
            )) {
                is CreateServiceResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = ""
                        )
                    }
                    onSuccess()
                }

                is CreateServiceResult.Failure -> {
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

