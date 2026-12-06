package com.dev.groomi.pets.dto.create

import android.net.Uri
import com.dev.groomi.pets.dto.enums.PetGender
import com.dev.groomi.pets.dto.enums.PetSpecies
import java.time.LocalDate
import java.util.UUID

data class CreatePetRequest(
    val customerId: UUID?,
    val name: String,
    val species: PetSpecies?,
    val breed: String?,
    val gender: PetGender?,
    val dateOfBirth: String?,
    val weight: String?,
    val notes: String?,
    val photoUrl: String?,
    val groomerToken: String
)

//{
//
//        "customerId": "1c55a76a-7832-4a44-ae28-94118813d26c",
//
//        "name": "Charlie",
//
//        "species": "DOG",
//
//        "breed": "Golden Retriever",
//
//        "gender": "MALE",
//
//        "dateOfBirth": "2021-04-12",
//
//        "weight": 32.50,
//
//        "notes": "Friendly and energetic. Needs regular brushing.",
//
//        "photoUrl": "https://images.unsplash.com/photo-1552053831-71594a27632d",
//
//        "groomerToken": "{{mbmToken}}"

//}


