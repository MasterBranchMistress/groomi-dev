package com.dev.groomi.services.repository

import com.dev.groomi.services.dto.read.ReadAllServicesResponse
import com.dev.groomi.shared.network.ApiResponse
import java.util.UUID


sealed interface ReadAllServicesResult{
    data class Success(
        val data: ApiResponse<ReadAllServicesResponse>
    ): ReadAllServicesResult
    data class Failure(
        val error: String
    ): ReadAllServicesResult
}



interface ServiceRepositoryInterface {

    suspend fun readAllServices(businessId: UUID): ReadAllServicesResult
}

