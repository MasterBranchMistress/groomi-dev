package com.dev.groomi.pets.dto

import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

data class ReadPetResponse(
    val id: UUID,
    val customerId: UUID,
    val name: String,
    val species: PetSpecies?,
    val breed: String?,
    val gender: PetGender?,
    val dob: LocalDate?,
    val weight: BigDecimal?,
    val notes: String?,
    val photoUrl: String?
)
//pet.getId(),
//pet.getCustomerId(),
//pet.getName(),
//pet.getSpecies(),
//pet.getBreed(),
//pet.getGender(),
//pet.getDateOfBirth(),
//pet.getWeight(),
//pet.getNotes(),
//pet.getPhotoUrl()

