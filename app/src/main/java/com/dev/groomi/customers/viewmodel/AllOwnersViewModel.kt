package com.dev.groomi.customers.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryResponse
import com.dev.groomi.customers.repository.OwnerRepository
import com.dev.groomi.customers.repository.OwnerRepositoryInterface
import com.dev.groomi.customers.repository.ReadAllOwnersResult
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AllCustomersUiState(
    val isLoading: Boolean = false,
    val customers: List<OwnerSummaryResponse> = emptyList(),
    val error: String = ""
)



@HiltViewModel
class AllOwnersViewModel @Inject constructor(
    private val repository: OwnerRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(AllCustomersUiState())

    val uiState: StateFlow<AllCustomersUiState> =
        _uiState.asStateFlow()

    fun readAllPetOwners() {
        viewModelScope.launch {

            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            when (val result = repository.readAllPetOwners()) {
                is ReadAllOwnersResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            customers = result.data.data.customers,
                            error = ""
                        )
                    }
                }

                is ReadAllOwnersResult.Failure -> {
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
}