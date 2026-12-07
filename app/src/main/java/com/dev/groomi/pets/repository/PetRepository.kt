package com.dev.groomi.pets.repository

import android.content.Context
import android.util.Log
import androidx.core.net.toUri
import com.dev.groomi.pets.api.PetApi
import com.dev.groomi.pets.dto.create.CreatePetRequest
import com.dev.groomi.pets.dto.delete.DeletePetRequest
import com.dev.groomi.pets.dto.read.ReadOwnersPetsRequest
import com.dev.groomi.pets.dto.read.ReadPetRequest
import com.dev.groomi.pets.dto.update.UpdatePetRequest
import com.dev.groomi.shared.aws.api.AwsApi
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import com.dev.groomi.shared.utils.produceUrl
import dagger.hilt.android.qualifiers.ApplicationContext
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class PetRepository @Inject constructor(
    private val api: PetApi,
    private val tokenManager: TokenManager,
    private val awsApi: AwsApi,
    @param:ApplicationContext private val context: Context


) : PetsRepositoryInterface {

    override suspend fun readOwnersPets(customerId: UUID?): ReadOwnersPetsResult {
        return try {
            val response = api.readOwnersPets(
                ReadOwnersPetsRequest(
                    customerId,
                    tokenManager.getToken().toString()
                )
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
        return try {
            val response = api.readPet(ReadPetRequest(petId, tokenManager.getToken().toString()))
            ReadPetResult.Success(response)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            ReadPetResult.Failure(errorResponse)
        } catch (error: IOException) {
            ReadPetResult.Failure(error.message.toString())
        }
    }

    override suspend fun deletePet(petId: UUID): DeletePetResult {
        return try {
            val response =
                api.deletePet(DeletePetRequest(petId, tokenManager.getToken().toString()))
            DeletePetResult.Success(response)
        } catch (error: HttpException) {
            DeletePetResult.Failure(parseErrorMessage(error))
        } catch (error: IOException) {
            DeletePetResult.Failure("Error: $error")
        }
    }

    override suspend fun createPet(request: CreatePetRequest): CreatePetResult {
        val photoUri = request.photoUrl?.toUri();
        val uploadedUrl = produceUrl(photoUri, "pet-photo", awsApi, context)
        return try {
            val response = api.createPet(
                CreatePetRequest(
                    request.customerId,
                    request.name,
                    request.species,
                    request.breed,
                    request.gender,
                    request.dateOfBirth,
                    request.weight,
                    request.notes,
                    uploadedUrl,
                    tokenManager.getToken().toString()
                )
            )
            CreatePetResult.Success(response)
        } catch (error: HttpException) {
            CreatePetResult.Failure(parseErrorMessage(error))
        } catch (error: IOException) {
            CreatePetResult.Failure("Network Unavailable. Please try again")
        }
    }

    override suspend fun updatePet(request: UpdatePetRequest): UpdatePetResult {
        return try {
            val photoUrl = request.photoUrl?.toUri()
            val originalPhoto =  request.photoUrl
            val uploadedPhoto = if(photoUrl?.scheme.equals("content")){
                produceUrl(request.photoUrl?.toUri(), "pet-photo", awsApi, context)
            } else {
                originalPhoto
            }
            val response = api.updatePet(
                UpdatePetRequest(
                    id = request.id,
                    customerId = request.customerId,
                    name = request.name,
                    species = request.species,
                    breed = request.breed,
                    gender = request.gender,
                    dateOfBirth = request.dateOfBirth,
                    weight = request.weight,
                    notes = request.notes,
                    photoUrl = uploadedPhoto,
                    groomerToken = tokenManager.getToken().toString()
                )
            )

            Log.d("GROOMI_UPDATE_PET", "API update successful")
            UpdatePetResult.Success(response)

        } catch (error: HttpException) {
            Log.e("GROOMI_UPDATE_PET", "HTTP ${error.code()}: ${error.response()?.errorBody()?.string()}")
            UpdatePetResult.Failure(parseErrorMessage(error))
        } catch (error: Exception) {
            Log.e("GROOMI_UPDATE_PET", "Update failed", error)
            UpdatePetResult.Failure(
                error.message ?: "Unable to update pet."
            )
        }
    }
}

