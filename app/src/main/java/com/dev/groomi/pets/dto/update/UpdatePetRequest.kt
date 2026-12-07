package com.dev.groomi.pets.dto.update

import com.dev.groomi.pets.dto.enums.PetGender
import com.dev.groomi.pets.dto.enums.PetSpecies
import java.math.BigDecimal
import java.util.UUID

data class UpdatePetRequest(
    val id: UUID?,
    val customerId: UUID?,
    val name: String,
    val species: PetSpecies,
    val breed: String,
    val gender: PetGender,
    val dateOfBirth: String,
    val weight: BigDecimal,
    val notes: String,
    val photoUrl: String?,
    val groomerToken: String
)

//public class UpdatePetRequest {
//    private UUID id;
//    private UUID customerId;
//    private String name;
//    private PetSpecies species;
//    private String breed;
//    private PetGender gender;
//    private String dateOfBirth;
//    private BigDecimal weight;
//    private String notes;
//    private String photoUrl;
//    private String groomerToken;
//}


