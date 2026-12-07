package com.dev.groomi.services.viewmodel

import androidx.lifecycle.ViewModel
import com.dev.groomi.services.dto.read.ReadServiceResponse
import com.dev.groomi.services.repository.ServiceRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

data class ServiceUiState(
    val isLoading: Boolean = false,
    val service: ReadServiceResponse,
    val error: String = ""
)

@HiltViewModel
class ServiceViewModel @Inject constructor(
    private val repository: ServiceRepositoryInterface
) : ViewModel() {

}

