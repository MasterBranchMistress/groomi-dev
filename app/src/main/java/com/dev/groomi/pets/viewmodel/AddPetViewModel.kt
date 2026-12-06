package com.dev.groomi.pets.viewmodel

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dev.groomi.pets.dto.create.CreatePetRequest
import com.dev.groomi.pets.dto.enums.PetGender
import com.dev.groomi.pets.dto.enums.PetSpecies
import com.dev.groomi.pets.repository.CreatePetResult
import com.dev.groomi.pets.repository.PetsRepositoryInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject

data class AddPetUiState(
    val isLoading:  Boolean = false,
    val customerId: UUID,
    val name: String,
    val species: PetSpecies?,
    val breed: String?,
    val gender: PetGender?,
    val dateOfBirth: String?,
    val chosenLocalDate: LocalDate?,
    val weight: String?,
    val notes: String?,
    val photoUrl: String? = "",
    val error:  String,
    val groomerToken: String
)


@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class AddPetViewModel @Inject constructor(
    private val repository: PetsRepositoryInterface,
) : ViewModel(){

    private val _uiState = MutableStateFlow(AddPetUiState(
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
    val uiState: StateFlow<AddPetUiState> =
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
    fun onBreedChange(breed: String?){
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
    fun onNoteChange(notes: String?){
        _uiState.update {
            it.copy(notes = notes, error = "")
        }
    }
    fun onPhotoUrlChange(photoUrl: String?){
        _uiState.update {
            it.copy(photoUrl = photoUrl, error = "")
        }
    }

    fun resetForm(){
        _uiState.update {
            it.copy(
                name = "",
                species = PetSpecies.OTHER,
                breed = "",
                gender = PetGender.UNKNOWN,
                notes = "",
                dateOfBirth = "",
                weight = "0",
                photoUrl = ""
            )
        }
    }

    fun addPet(
        customerId: UUID?,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = "")
            }

            try {

                when (val result = repository.createPet(
                    CreatePetRequest(
                        customerId,
                        uiState.value.name,
                        uiState.value.species,
                        uiState.value.breed,
                        uiState.value.gender,
                        uiState.value.dateOfBirth,
                        uiState.value.weight,
                        uiState.value.notes,
                        uiState.value.photoUrl,
                        uiState.value.groomerToken
                    )
                )) {
                    is CreatePetResult.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = ""
                            )
                        }
                        onSuccess()
                    }

                    is CreatePetResult.Failure -> {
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
                val error = e.message ?: "Unable to create pet."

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

