package com.dev.groomi.customers.repository

import android.net.Uri
import com.dev.groomi.customers.dto.owner_summary.add.AddCustomerResponse
import com.dev.groomi.customers.dto.owner_summary.delete.DeleteCustomerResponse
import com.dev.groomi.customers.dto.owner_summary.read.GetAllCustomersResponse
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryResponse
import com.dev.groomi.customers.dto.owner_summary.update.Customer
import com.dev.groomi.customers.dto.owner_summary.update.UpdateCustomerResponse
import com.dev.groomi.shared.aws.dto.UploadPhotoResponse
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

sealed interface  DeleteCustomerResult{
    data class Success(
        val data: ApiResponse<DeleteCustomerResponse>
    ): DeleteCustomerResult
    data class Failure(
        val error: String
    ): DeleteCustomerResult
}

sealed interface UploadPhotoResult{
    data class Success(
        val data: UploadPhotoResponse
    ): UploadPhotoResult
    data class Failure(
        val error: String
    ): UploadPhotoResult
}
sealed interface UpdateCustomerResult{
    data class Success(
        val data: ApiResponse<UpdateCustomerResponse>
    ): UpdateCustomerResult
    data class Failure(
        val error: String
    ): UpdateCustomerResult
}
interface OwnerRepositoryInterface {
    suspend fun readPetOwner(ownerId: UUID, groomerToken: String): ReadOwnerResult
    suspend fun readAllPetOwners(): ReadAllOwnersResult
    suspend fun  addPetOwner(
        firstName: String,
        lastName: String,
        email: String,
        phoneNumber: String,
        photoUrl: Uri
    ): AddCustomerResult

    suspend fun uploadPhoto(
        uri: Uri
    ): UploadPhotoResult

    suspend fun deletePetOwner(ownerId: UUID?): DeleteCustomerResult

    suspend fun updatePetOwner(
        customerId: UUID,
        firstName: String,
        lastName: String,
        email: String,
        phoneNumber: String,
        photoUrl: Uri,
        originalPhoto: String
    ): UpdateCustomerResult
}

