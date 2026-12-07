package com.dev.groomi.pets.api

import com.dev.groomi.pets.dto.create.CreatePetRequest
import com.dev.groomi.pets.dto.create.CreatePetResponse
import com.dev.groomi.pets.dto.delete.DeletePetRequest
import com.dev.groomi.pets.dto.delete.DeletePetResponse
import com.dev.groomi.pets.dto.read.ReadOwnersPetsRequest
import com.dev.groomi.pets.dto.read.ReadOwnersPetsResponse
import com.dev.groomi.pets.dto.read.ReadPetRequest
import com.dev.groomi.pets.dto.read.ReadPetResponse
import com.dev.groomi.pets.dto.update.UpdatePetRequest
import com.dev.groomi.pets.dto.update.UpdatePetResponse
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface PetApi {

    @POST("pets/read-customer-pets")
    suspend fun readOwnersPets(
        @Body request: ReadOwnersPetsRequest
    ): ApiResponse<ReadOwnersPetsResponse>

    @POST
        ("pets/read-pet")
    suspend fun readPet(
        @Body request: ReadPetRequest
    ): ApiResponse<ReadPetResponse>

    @POST
        ("pets/delete-pet")
    suspend fun deletePet(
        @Body request: DeletePetRequest
    ): ApiResponse<DeletePetResponse>

    @POST
        ("pets/create-pet")
    suspend fun createPet(
        @Body request: CreatePetRequest
    ): ApiResponse<CreatePetResponse>

    @POST
        ("pets/update-pet")
    suspend fun updatePet(
        @Body request: UpdatePetRequest
    ): ApiResponse<UpdatePetResponse>



}

