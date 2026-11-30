package com.dev.groomi.customers.repository

import android.util.Log
import com.dev.groomi.customers.api.OwnerApi
import com.dev.groomi.customers.dto.owner_summary.add.AddCustomerRequest
import com.dev.groomi.customers.dto.owner_summary.read.GetAllCustomersRequest
import com.dev.groomi.customers.dto.owner_summary.read.OwnerSummaryRequest
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class OwnerRepository @Inject constructor(
    private val api: OwnerApi,
    private val tokenManager: TokenManager
) : OwnerRepositoryInterface {

    override suspend fun readPetOwner(
        ownerId: UUID, groomerToken: String
    ): ReadOwnerResult {
        return try {
            val response = api.readPetOwner(
                OwnerSummaryRequest(ownerId
                    , tokenManager.getToken().toString())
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
        return try{
            val response =  api.readAllPetOwners(GetAllCustomersRequest(tokenManager.getToken().toString()))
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
        photoUrl: String
    ): AddCustomerResult {
        return try{
            val response = api.addCustomer(AddCustomerRequest(firstName, lastName, email, phoneNumber, photoUrl, tokenManager.getToken().toString()))
            AddCustomerResult.Success(response)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            error.printStackTrace()
            AddCustomerResult.Failure(errorResponse)
        } catch (error: IOException) {
            AddCustomerResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }
}

