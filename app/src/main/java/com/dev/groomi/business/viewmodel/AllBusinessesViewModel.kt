package com.dev.groomi.business.viewmodel

import com.dev.groomi.business.repository.BusinessRepositoryInterface
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.business.dto.read.ReadBusinessResponse
import com.dev.groomi.business.repository.ReadAllBusinessesResult
import com.dev.groomi.business.repository.ReadBusinessResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class AllBusinessesUiState(
    val isLoading: Boolean = false,
    val businesses: List<ReadBusinessResponse> =  emptyList(),
    val error: String = ""
)

@HiltViewModel
class AllBusinessesViewModel @Inject constructor(
    private val repository: BusinessRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(AllBusinessesUiState())
    val uiState: StateFlow<AllBusinessesUiState> = _uiState.asStateFlow()

    fun onLoadAllBusinesses(businessGroupId: UUID) {
        _uiState.update {
            it.copy(
                isLoading = true,
            )
        }
        viewModelScope.launch {
            when(val result =  repository.readAllBusinesses(businessGroupId)){
                is ReadAllBusinessesResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            businesses = result.data.data.businesses,
                            error = ""
                        )
                    }
                }
                is ReadAllBusinessesResult.Failure -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            businesses = emptyList(),
                            error = result.error
                        )
                    }
                }
            }
        }
    }
}

