
package com.dev.groomi.services.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.services.dto.read.ReadServiceResponse
import com.dev.groomi.services.repository.ServiceRepositoryInterface
import com.dev.groomi.services.repository.DeleteServiceResult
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
    val services: List<ReadServiceResponse> = emptyList(),
    val error: String = ""
)

data class ServiceUiState(
    val isLoading: Boolean = false,
    val service: ReadServiceResponse? = null,
    val error: String = "",
    val confirmDeleteServiceDialogIsOpen: Boolean = false,
    val addServiceDialogIsOpen: Boolean =  false,
    val updateServiceDialogIsOpen: Boolean =  false,
)


@HiltViewModel
class ServicesViewModel @Inject constructor(
    private val repository: ServiceRepositoryInterface
) : ViewModel() {

    private val _updateServiceUiState = MutableStateFlow(UpdateServiceUiState())
    val updateServiceUiState: StateFlow<UpdateServiceUiState> = _updateServiceUiState.asStateFlow()
    private val _uiState = MutableStateFlow(ServicesUiState())
    private val _addServiceUiState = MutableStateFlow(AddServiceUiState())
    val uiState: StateFlow<ServicesUiState> = _uiState.asStateFlow()
    val addServiceUiState: StateFlow<AddServiceUiState> = _addServiceUiState.asStateFlow()

    private val _serviceUiState = MutableStateFlow(ServiceUiState())
    val serviceUiState: StateFlow<ServiceUiState> =
        _serviceUiState.asStateFlow()
    fun readAllServices(businessId: UUID) {
        Log.d("ServicesViewModel", "Business ID: $businessId")

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            when (val result = repository.readAllServices(businessId)) {

                is ReadAllServicesResult.Success -> {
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

    fun deleteService(
        serviceId: UUID,
        onSuccess: () -> Unit,
        onFailure: () -> Unit
    ) {
        viewModelScope.launch {

            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            when (val result = repository.deleteService(serviceId)) {

                is DeleteServiceResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = ""
                        )
                    }

                    closeDeleteDialog()
                    onSuccess()
                }

                is DeleteServiceResult.Failure -> {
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

    fun openDeleteDialog(serviceId: UUID) {
        val selectedService = _uiState.value.services
            .find { it.serviceId == serviceId }

        _serviceUiState.update {
            it.copy(
                service = selectedService,
                confirmDeleteServiceDialogIsOpen = true,
                error = ""
            )
        }
    }

    fun closeDeleteDialog() {
        _serviceUiState.update {
            it.copy(
                confirmDeleteServiceDialogIsOpen = false,
                service = null
            )
        }
    }

    fun openAddServiceDialog() {
        _serviceUiState.update {
            it.copy(
                addServiceDialogIsOpen = true,
                error = ""
            )
        }
    }
    fun closeAddServiceDialog() {
        _serviceUiState.update {
            it.copy(
                addServiceDialogIsOpen = false,
                error = ""
            )
        }
    }

    fun openUpdateServiceDialog(serviceId: UUID) {
        val selectedService = _uiState.value.services
            .find { it.serviceId == serviceId }
            ?: return

        _serviceUiState.update {
            it.copy(
                service = selectedService,
                updateServiceDialogIsOpen = true,
                error = ""
            )
        }

        _updateServiceUiState.update {
            it.copy(
                serviceId = serviceId,
                name = serviceUiState.value.service?.name ?: "Not Specified",
                description = serviceUiState.value.service?.description ?:"Not Specified",
                price = serviceUiState.value.service?.price.toString(),
                duration = serviceUiState.value.service?.duration.toString(),
                isActive = serviceUiState.value.service?.isActive ?: false
            )
        }
    }

    fun closeUpdateServiceDialog() {
        _serviceUiState.update {
            it.copy(
                updateServiceDialogIsOpen = false,
                error = ""
            )
        }
    }








}
