package com.dev.groomi.customers.repository

import android.content.Context
import android.net.Uri
import com.dev.groomi.customers.api.OwnerApi
import com.dev.groomi.customers.dto.owner_summary.add.AddCustomerRequest
import com.dev.groomi.customers.dto.owner_summary.delete.DeleteCustomerRequest
import com.dev.groomi.customers.dto.owner_summary.read.GetAllCustomersRequest
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryRequest
import com.dev.groomi.customers.dto.owner_summary.update.Customer
import com.dev.groomi.customers.dto.owner_summary.update.UpdateCustomerRequest
import com.dev.groomi.shared.aws.api.AwsApi
import com.dev.groomi.shared.aws.helpers.createImagePart
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class OwnerRepository @Inject constructor(
    private val api: OwnerApi,
    private val awsApi: AwsApi,
    private val tokenManager: TokenManager,
    @param:ApplicationContext private val context: Context
) : OwnerRepositoryInterface {

    override suspend fun readPetOwner(
        ownerId: UUID, groomerToken: String
    ): ReadOwnerResult {
        return try {
            val response = api.readPetOwner(
                OwnerSummaryRequest(
                    ownerId, tokenManager.getToken().toString()
                )
            )
            ReadOwnerResult.Success(response)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            ReadOwnerResult.Failure(errorResponse)
        } catch (error: IOException) {
            ReadOwnerResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }

    }

    override suspend fun readAllPetOwners(): ReadAllOwnersResult {
        return try {
            val response =
                api.readAllPetOwners(GetAllCustomersRequest(tokenManager.getToken().toString()))
            println("Customers received: ${response.data.customers.size}")
            ReadAllOwnersResult.Success(response)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            ReadAllOwnersResult.Failure(errorResponse)
        } catch (error: IOException) {
            ReadAllOwnersResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun addPetOwner(
        firstName: String,
        lastName: String,
        email: String,
        phoneNumber: String,
        photoUrl: Uri
    ): AddCustomerResult {
        return try {
        var uploadedPhotoUrl = "https://images.unsplash.com/photo-1772371272179-3ecc656fc677?q=80&w=880&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D";
        if(!photoUrl.path.isNullOrBlank()){
             uploadedPhotoUrl = when (val uploadResult = uploadPhoto(photoUrl)) {
                is UploadPhotoResult.Success -> {
                    uploadResult.data.url
                }

                is UploadPhotoResult.Failure -> {
                    return AddCustomerResult.Failure(uploadResult.error)
                }
            }
        }
            val allFieldsAreValid = firstName.isNotBlank() &&
                    lastName.isNotBlank() &&
                    email.isNotBlank() &&
                    phoneNumber.isNotBlank()

            if (!allFieldsAreValid) {
                return AddCustomerResult.Failure(
                    "One or More Fields are missing. " +
                            "Check the form and try again.")
            }

            val request = AddCustomerRequest(
                firstName,
                lastName,
                email,
                phoneNumber,
                uploadedPhotoUrl,
                tokenManager.getToken().toString()
            )

            val response = api.addCustomer(request)

            AddCustomerResult.Success(response)

        } catch (error: HttpException) {

            val errorResponse = parseErrorMessage(error)
            AddCustomerResult.Failure(errorResponse)

        } catch (error: IOException) {

            AddCustomerResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun uploadPhoto(uri: Uri): UploadPhotoResult {
        return try {
            val filePart = createImagePart(context, uri)
            val folder = "profile-photo".toRequestBody("text/plain".toMediaType())
            val response = awsApi.uploadPhoto(filePart, folder)
            UploadPhotoResult.Success(response)
        } catch (error: HttpException) {
            UploadPhotoResult.Failure(parseErrorMessage(error))
        } catch (error: IOException) {
            UploadPhotoResult.Failure(
                "Unable to upload photo. Check your internet connection."
            )
        }
    }

    override suspend fun deletePetOwner(ownerId: UUID?): DeleteCustomerResult {
        return try{
            val response =  api.deleteCustomer(DeleteCustomerRequest(ownerId, tokenManager.getToken().toString()))
            DeleteCustomerResult.Success(response)
        } catch(error: HttpException){
            DeleteCustomerResult.Failure("couldn't delete this customer. They may not exist or someone else may have deleted this record already. $error")
        } catch(error: IOException){
            DeleteCustomerResult.Failure("Network unavailable. Please check your internet connection. $error")
        }
    }

    override suspend fun updatePetOwner(
        customerId: UUID,
        firstName: String,
        lastName: String,
        email: String,
        phoneNumber: String,
        photoUrl: Uri,
        originalPhoto: String
    ): UpdateCustomerResult {
        return try {
            val uploadedPhotoUrl: String = if(!photoUrl.path.isNullOrBlank()){
                when (val uploadResult = uploadPhoto(photoUrl)) {
                    is UploadPhotoResult.Success -> {
                        uploadResult.data.url
                    }

                    is UploadPhotoResult.Failure -> {
                        return UpdateCustomerResult.Failure(uploadResult.error)
                    }
                }
            } else {
                originalPhoto
            }

            val request = UpdateCustomerRequest(
                ownerId = customerId,
                customer = Customer(
                    firstName = firstName,
                    lastName = lastName,
                    email = email,
                    phoneNumber = phoneNumber,
                    photoUrl = uploadedPhotoUrl
                ),
                groomerToken = tokenManager.getToken().toString()
            )

            val response = api.updateCustomer(request)

            UpdateCustomerResult.Success(response)

        } catch (error: HttpException) {
            UpdateCustomerResult.Failure(parseErrorMessage(error))

        } catch (error: IOException) {
            UpdateCustomerResult.Failure(
                "Network unavailable. Please check your internet connection."
            )
        }
    }
}

