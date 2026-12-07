package com.dev.groomi.pets.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.pets.dto.enums.PetGender
import com.dev.groomi.pets.dto.enums.PetSpecies
import com.dev.groomi.pets.dto.update.UpdatePetRequest
import com.dev.groomi.pets.repository.PetsRepositoryInterface
import com.dev.groomi.pets.repository.UpdatePetResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)


data class UpdatePetUiState (
    val isLoading: Boolean = false,
    val customerId: UUID = UUID.randomUUID(),
    val name: String = "",
    val species: PetSpecies = PetSpecies.OTHER,
    val breed: String = "",
    val gender: PetGender = PetGender.UNKNOWN,
    val dateOfBirth: String? = "",
    val chosenLocalDate: LocalDate? = LocalDate.now(),
    val weight: String? = "",
    val notes: String = "",
    val photoUrl: String?,
    val error: String = "",
    val groomerToken: String
)


@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class UpdatePetViewModel @Inject constructor(
    private val repository: PetsRepositoryInterface,
) : ViewModel(){

    private val _uiState = MutableStateFlow(UpdatePetUiState(
        isLoading = false,
        customerId = UUID.randomUUID(),
        name = "",
        species = PetSpecies.OTHER,
        breed = "",
        gender = PetGender.UNKNOWN,
        dateOfBirth = "",
        weight = "0",
        notes = "",
        photoUrl = "",
        error = "",
        chosenLocalDate = LocalDate.now(),
        groomerToken = ""
    ))

    @RequiresApi(Build.VERSION_CODES.O)
    val uiState: StateFlow<UpdatePetUiState> =
        _uiState.asStateFlow()
    fun onNameChange(name: String){
        _uiState.update {
            it.copy(name = name, error = "")
        }
    }

    fun onSpeciesChange(species: PetSpecies){
        _uiState.update {
            it.copy(species = species, error = "")
        }
    }
    fun onBreedChange(breed: String){
        _uiState.update {
            it.copy(breed = breed, error = "")
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun onGenderChange(gender: PetGender){
        _uiState.update {
            it.copy(gender = gender, error = "")
        }
    }
    fun onDOBChange(chosenLocalDate: LocalDate?){
        _uiState.update {
            it.copy(chosenLocalDate = chosenLocalDate,
                dateOfBirth = chosenLocalDate.toString(),
                error = "")
        }
    }
    fun onWeightChange(weight: String?){
        _uiState.update {
            it.copy(weight = weight, error = "")
        }
    }
    fun onNoteChange(notes: String){
        _uiState.update {
            it.copy(notes = notes, error = "")
        }
    }
    fun onPhotoUrlChange(photoUrl: String?){
        _uiState.update {
            it.copy(photoUrl = photoUrl, error = "")
        }
    }

    fun resetForm(pet: PetUiState){
        val pet = pet.pet
        _uiState.update {
            it.copy(
                name =pet.name,
                species = pet.species,
                breed = pet.breed,
                gender = pet.gender,
                notes = pet.notes,
                dateOfBirth = pet.dateOfBirth,
                weight = pet.weight.toString(),
                photoUrl = pet.photoUrl
            )
        }
    }

    fun initialize(pet: PetUiState) {
        val pet =  pet.pet
        _uiState.update {
            it.copy(
                customerId = pet.customerId,
                name = pet.name,
                species = pet.species,
                breed = pet.breed,
                gender = pet.gender,
                notes = pet.notes,
                dateOfBirth = pet.dateOfBirth,
                weight = pet.weight.toString(),
                photoUrl = pet.photoUrl,
                error = ""
            )
        }
    }

    fun updatePet(
        petId: UUID?,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            try {
                when (val result = repository.updatePet(
                    UpdatePetRequest(
                        id = petId,
                        customerId = uiState.value.customerId,
                        name = uiState.value.name,
                        species = uiState.value.species,
                        breed = uiState.value.breed,
                        gender = uiState.value.gender,
                        dateOfBirth = uiState.value.dateOfBirth.toString(),
                        weight = uiState.value.weight?.toBigDecimal() ?: 0.toBigDecimal(),
                        notes = uiState.value.notes,
                        photoUrl = uiState.value.photoUrl,
                        groomerToken = uiState.value.groomerToken
                    )
                )) {
                    is UpdatePetResult.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = ""
                            )
                        }
                        onSuccess()
                    }

                    is UpdatePetResult.Failure -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.error
                            )
                        }
                        onFailure(result.error)
                    }
                }
            } catch (e: Exception) {
                val error = e.message ?: "Unable to update pet."

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error
                    )
                }
                onFailure(error)
            }
        }
    }
}

