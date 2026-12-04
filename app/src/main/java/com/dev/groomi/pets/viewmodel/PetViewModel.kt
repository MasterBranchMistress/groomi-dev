package com.dev.groomi.pets.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.pets.dto.PetGender
import com.dev.groomi.pets.dto.PetSpecies
import com.dev.groomi.pets.dto.ReadPetResponse
import com.dev.groomi.pets.repository.PetsRepositoryInterface
import com.dev.groomi.pets.repository.ReadPetResult
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID

data class PetUiState(
    val isLoading: Boolean = false,
    val pet: ReadPetResponse = ReadPetResponse(
        id = UUID.randomUUID(),
        customerId = UUID.randomUUID(),
        name = "",
        species = PetSpecies.OTHER,
        breed = "",
        gender = PetGender.UNKNOWN,
        dateOfBirth = "",
        weight = 0.toBigDecimal(),
        notes = "",
        photoUrl = ""
    ),
    val error: String? = ""
)

@HiltViewModel
class PetViewModel @Inject constructor(
    private val repository: PetsRepositoryInterface,
) : ViewModel() {

    private val _uiState = MutableStateFlow(PetUiState())

    val uiState: StateFlow<PetUiState> =
        _uiState.asStateFlow()

    fun readPet(petId: UUID?) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            when (val result = repository.readPet(petId)) {
                is ReadPetResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            pet = result.data.data,
                            error = ""
                        )
                    }
                }

                is ReadPetResult.Failure -> {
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

