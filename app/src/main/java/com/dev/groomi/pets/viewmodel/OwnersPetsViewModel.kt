package com.dev.groomi.pets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.pets.dto.read.ReadPetResponse
import com.dev.groomi.pets.repository.PetsRepositoryInterface
import com.dev.groomi.pets.repository.ReadOwnersPetsResult
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class OwnerPetsUistate(
    val isLoading: Boolean = false,
    val pets: List<ReadPetResponse> = emptyList(),
    val error: String = ""
)

@HiltViewModel
class OwnersPetsViewModel @Inject constructor(
    private val repository: PetsRepositoryInterface,
) : ViewModel() {

    private val _uiState = MutableStateFlow(OwnerPetsUistate())

    val uiState: StateFlow<OwnerPetsUistate> =
        _uiState.asStateFlow()

    fun readOwnersPets(customerId: UUID) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            when (val result = repository.readOwnersPets(customerId)) {
                is ReadOwnersPetsResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            pets = result.data.data.pets,
                            error = ""
                        )
                    }
                }

                is ReadOwnersPetsResult.Failure -> {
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

