package com.dev.groomi.pets.api

import com.dev.groomi.pets.dto.ReadOwnersPetsRequest
import com.dev.groomi.pets.dto.ReadOwnersPetsResponse
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface PetApi {

    @POST("pets/read-customer-pets")
    suspend fun readOwnersPets(
        @Body request: ReadOwnersPetsRequest
    ): ApiResponse<ReadOwnersPetsResponse>
}

