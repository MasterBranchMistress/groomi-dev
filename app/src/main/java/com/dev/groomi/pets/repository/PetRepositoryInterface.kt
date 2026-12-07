package com.dev.groomi.pets.repository

import com.dev.groomi.pets.dto.create.CreatePetRequest
import com.dev.groomi.pets.dto.create.CreatePetResponse
import com.dev.groomi.pets.dto.delete.DeletePetResponse
import com.dev.groomi.pets.dto.read.ReadOwnersPetsResponse
import com.dev.groomi.pets.dto.read.ReadPetResponse
import com.dev.groomi.pets.dto.update.UpdatePetRequest
import com.dev.groomi.pets.dto.update.UpdatePetResponse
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

sealed interface DeletePetResult{
    data class Success(
        val data: ApiResponse<DeletePetResponse>
    ): DeletePetResult

    data class Failure(
        val error: String
    ): DeletePetResult
}

sealed interface CreatePetResult{
    data class Success(
        val data: ApiResponse<CreatePetResponse>
    ): CreatePetResult

    data class Failure(
        val error: String
    ): CreatePetResult
}

sealed interface UpdatePetResult{
    data class Success(
        val data: ApiResponse<UpdatePetResponse>
    ): UpdatePetResult
    data class Failure(
        val error: String
    ): UpdatePetResult
}

interface PetsRepositoryInterface {
    suspend fun readOwnersPets(customerId: UUID?): ReadOwnersPetsResult
    suspend fun readPet(petId: UUID?): ReadPetResult
    suspend fun deletePet(petId: UUID): DeletePetResult
    suspend fun  createPet(request: CreatePetRequest): CreatePetResult
    suspend fun updatePet(request: UpdatePetRequest): UpdatePetResult
}

