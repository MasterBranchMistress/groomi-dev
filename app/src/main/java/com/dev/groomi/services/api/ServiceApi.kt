package com.dev.groomi.services.api

import com.dev.groomi.services.dto.create.CreateServiceRequest
import com.dev.groomi.services.dto.create.CreateServiceResponse
import com.dev.groomi.services.dto.delete.DeleteServiceRequest
import com.dev.groomi.services.dto.delete.DeleteServiceResponse
import com.dev.groomi.services.dto.read.ReadAllServicesRequest
import com.dev.groomi.services.dto.read.ReadAllServicesResponse
import com.dev.groomi.services.dto.read.ReadServiceRequest
import com.dev.groomi.services.dto.read.ReadServiceResponse
import com.dev.groomi.services.dto.update.UpdateServiceRequest
import com.dev.groomi.services.dto.update.UpdateServiceResponse
import com.dev.groomi.services.repository.DeleteServiceResult
import com.dev.groomi.shared.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApi {

    @POST("services/read-services")
    suspend fun readAllServices(
        @Body request: ReadAllServicesRequest
    ): ApiResponse<ReadAllServicesResponse>

    @POST("services/delete-service")
    suspend fun deleteService(
        @Body request: DeleteServiceRequest
    ): ApiResponse<DeleteServiceResponse>

    @POST("services/read-service")
    suspend fun readService(
        @Body request: ReadServiceRequest
    ): ApiResponse<ReadServiceResponse>

    @POST("services/create-service")
    suspend fun createService(
        @Body request: CreateServiceRequest
    ): ApiResponse<CreateServiceResponse>

    @POST("services/update-service")
    suspend fun updateService(
        @Body request: UpdateServiceRequest
    ): ApiResponse<UpdateServiceResponse>



}

