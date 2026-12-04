package com.dev.groomi.pets.repository

import com.dev.groomi.pets.dto.ReadOwnersPetsResponse
import com.dev.groomi.pets.dto.ReadPetResponse
import com.dev.groomi.shared.network.ApiResponse
import java.util.UUID

sealed interface ReadOwnersPetsResult{

    data class Success(
        val data: ApiResponse<ReadOwnersPetsResponse>
    ): ReadOwnersPetsResult
    data class Failure(val message: String): ReadOwnersPetsResult
}
sealed interface ReadPetResult{
    data class Success(
        val data: ApiResponse<ReadPetResponse>
    ): ReadPetResult
    data class Failure(
        val error: String
    ): ReadPetResult
}

interface PetsRepositoryInterface {
    suspend fun readOwnersPets(customerId: UUID?): ReadOwnersPetsResult
    suspend fun readPet(petId: UUID?): ReadPetResult
}

