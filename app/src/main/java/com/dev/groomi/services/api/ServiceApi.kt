package com.dev.groomi.services.api

import com.dev.groomi.services.dto.read.ReadAllServicesRequest
import com.dev.groomi.services.dto.read.ReadAllServicesResponse
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApi {

    @POST("services/read-services")
    suspend fun readAllServices(
        @Body request: ReadAllServicesRequest
    ): ApiResponse<ReadAllServicesResponse>
}

