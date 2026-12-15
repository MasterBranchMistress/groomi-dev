package com.dev.groomi.services.repository

import com.dev.groomi.services.dto.create.CreateServiceResponse
import com.dev.groomi.services.dto.delete.DeleteServiceResponse
import com.dev.groomi.services.dto.read.ReadAllServicesResponse
import com.dev.groomi.services.dto.read.ReadServiceResponse
import com.dev.groomi.services.dto.update.UpdateServiceResponse
import com.dev.groomi.shared.network.ApiResponse
import java.math.BigDecimal
import java.util.UUID


sealed interface ReadAllServicesResult{
    data class Success(
        val data: ApiResponse<ReadAllServicesResponse>
    ): ReadAllServicesResult
    data class Failure(
        val error: String
    ): ReadAllServicesResult
}

sealed interface DeleteServiceResult {
    data class Success(
        val data: ApiResponse<DeleteServiceResponse>
    ): DeleteServiceResult

    data class Failure(
        val error: String
    ):  DeleteServiceResult
}

sealed interface ReadServiceResult {
    data class Success(
        val data: ApiResponse<ReadServiceResponse>
    ): ReadServiceResult

    data class Failure(
        val error: String
    ): ReadServiceResult
}

sealed interface UpdateServiceResult{
    data class Success(
        val data: ApiResponse<UpdateServiceResponse>
    ): UpdateServiceResult

    data class Failure(
        val error:  String
    ): UpdateServiceResult
}

sealed interface CreateServiceResult {
    data class Success(
        val data: ApiResponse<CreateServiceResponse>
    ): CreateServiceResult

    data class Failure(
        val error: String
    ): CreateServiceResult
}
interface ServiceRepositoryInterface {

    suspend fun readAllServices(businessId: UUID?): ReadAllServicesResult
    suspend fun deleteService(serviceId: UUID): DeleteServiceResult

    suspend fun  readService(serviceId: UUID):ReadServiceResult

    suspend fun  createService(
        businessId: UUID,
        name: String,
        description: String,
        price: String,
        duration: String,
        isActive: Boolean
    ): CreateServiceResult

    suspend fun updateService(
        serviceId: UUID,
        name: String,
        description: String,
        price: String,
        duration: String,
        isActive: Boolean
    ): UpdateServiceResult


}

