package com.dev.groomi.customers.repository

import com.dev.groomi.customers.dto.owner_summary.add.AddCustomerResponse
import com.dev.groomi.customers.dto.owner_summary.read.GetAllCustomersResponse
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryResponse
import com.dev.groomi.shared.network.ApiResponse
import java.util.UUID

sealed interface ReadOwnerResult{

    data class Success(
        val data: ApiResponse<OwnerSummaryResponse>
    ): ReadOwnerResult
    data class Failure(val message: String): ReadOwnerResult
}

sealed interface  ReadAllOwnersResult{
    data class Success(
        val data: ApiResponse<GetAllCustomersResponse>
    ): ReadAllOwnersResult
    data class  Failure(val message: String): ReadAllOwnersResult
}
sealed interface AddCustomerResult{
    data class Success(
        val data: ApiResponse<AddCustomerResponse>
    ): AddCustomerResult

    data class  Failure(
        val error: String
    ): AddCustomerResult
}

interface OwnerRepositoryInterface {
    suspend fun readPetOwner(ownerId: UUID, groomerToken: String): ReadOwnerResult
    suspend fun readAllPetOwners(): ReadAllOwnersResult
    suspend fun  addPetOwner(
        firstName: String,
        lastName: String,
        email: String,
        phoneNumber: String,
        photoUrl:String
    ): AddCustomerResult
}

