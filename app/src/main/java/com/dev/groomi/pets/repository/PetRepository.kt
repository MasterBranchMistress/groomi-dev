package com.dev.groomi.pets.repository

import com.dev.groomi.customers.api.OwnerApi
import com.dev.groomi.pets.api.PetApi
import com.dev.groomi.pets.dto.ReadOwnersPetsRequest
import com.dev.groomi.pets.dto.ReadPetRequest
import com.dev.groomi.pets.dto.ReadPetResponse
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class PetRepository @Inject constructor(
    private val api: PetApi,
    private val tokenManager: TokenManager
) : PetsRepositoryInterface {

    override suspend fun readOwnersPets(customerId: UUID?): ReadOwnersPetsResult {
        return try {
            val response = api.readOwnersPets(
                ReadOwnersPetsRequest(customerId,
                     tokenManager.getToken().toString())
            )
            println("Customers pets: ${response.data}")
            ReadOwnersPetsResult.Success(response)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            ReadOwnersPetsResult.Failure(errorResponse)
        } catch (error: IOException) {
            ReadOwnersPetsResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun readPet(petId: UUID?): ReadPetResult {
        return try{
            val response =  api.readPet(ReadPetRequest(petId, tokenManager.getToken().toString()))
            ReadPetResult.Success(response)
        } catch (error: HttpException){
            val errorResponse = parseErrorMessage(error)
            ReadPetResult.Failure(errorResponse)
        } catch (error: IOException){
            ReadPetResult.Failure(error.message.toString())
        }
    }
}

