package com.dev.groomi.business.repository

import android.content.Context
import android.util.Log
import androidx.core.net.toUri
import com.dev.groomi.business.api.BusinessApi
import com.dev.groomi.business.dto.create.CreateBusinessRequest
import com.dev.groomi.business.dto.delete.DeleteBusinessRequest
import com.dev.groomi.business.dto.read.ReadAllBusinessesRequest
import com.dev.groomi.business.dto.read.ReadBusinessRequest
import com.dev.groomi.business.dto.read.ReadGroomerDropdownOptionsRequest
import com.dev.groomi.business.dto.update.UpdateBusinessRequest
import com.dev.groomi.shared.aws.api.AwsApi
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import com.dev.groomi.shared.utils.produceUrl
import dagger.hilt.android.qualifiers.ApplicationContext
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class BusinessRepository @Inject constructor(
    private val api: BusinessApi,
    private val tokenManager: TokenManager,
    private val awsApi: AwsApi,
    @param:ApplicationContext private val context: Context
) : BusinessRepositoryInterface {

    override suspend fun readGroomerDropdownOptions(
        businessGroupId: UUID?
    ): ReadGroomerDropdownResult {
        return try {
            val response = api.readGroomerDropdownOptions(
                ReadGroomerDropdownOptionsRequest(
                    businessGroupId,
                    tokenManager.getToken().toString()
                )
            )
            Log.d("GROOMER_API_CALL: ", "$response | $businessGroupId")
            ReadGroomerDropdownResult.Success(
                response
            )
        } catch (error: HttpException) {
            Log.d("GROOMER_ERR: ", error.response().toString())
            val errorResponse = parseErrorMessage(error)
            ReadGroomerDropdownResult.Failure(errorResponse)
        } catch (error: IOException) {
            ReadGroomerDropdownResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun readBusiness(businessId: UUID): ReadBusinessResult {
        return try {
            val response = api.readBusiness(
                ReadBusinessRequest(
                    businessId,
                    tokenManager.getToken().toString()
                )
            );
            ReadBusinessResult.Success(response)
        } catch (error: HttpException) {
            Log.d("GROOMER_ERR: ", error.response().toString())
            val errorResponse = parseErrorMessage(error)
            ReadBusinessResult.Failure(errorResponse)
        } catch (error: IOException) {
            ReadBusinessResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun readAllBusinesses(businessGroupId: UUID): ReadAllBusinessesResult {
        return try {
            val response = api.readAllBusinesses(
                ReadAllBusinessesRequest(
                    businessGroupId,
                    tokenManager.getToken().toString()
                )
            );
            ReadAllBusinessesResult.Success(response)
        } catch (error: HttpException) {
            Log.d("GROOMER_ERR: ", error.response().toString())
            val errorResponse = parseErrorMessage(error)
            ReadAllBusinessesResult.Failure(errorResponse)
        } catch (error: IOException) {
            ReadAllBusinessesResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun createBusiness(request: CreateBusinessRequest): CreateBusinessResult {
        val photoUri = request.businessLogo?.toUri();
        val uploadedUrl = produceUrl(photoUri, "business-logos", awsApi, context)
        return try {
            val response = api.createBusiness(
                CreateBusinessRequest(
                    groomerToken = tokenManager.getToken().toString(),
                    businessGroupId = request.businessGroupId,
                    name = request.name,
                    email = request.email,
                    phoneNumber = request.phoneNumber,
                    addressLine1 = request.addressLine1,
                    addressLine2 = request.addressLine2,
                    city = request.city,
                    state =  request.state,
                    postalCode = request.postalCode,
                    country = request.country,
                    businessLogo = uploadedUrl
                )
            );
            CreateBusinessResult.Success(response)
        } catch (error: HttpException) {
            Log.d("GROOMER_ERR: ", error.response().toString())
            val errorResponse = parseErrorMessage(error)
            CreateBusinessResult.Failure(errorResponse)
        } catch (error: IOException) {
            CreateBusinessResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun updateBusiness(request: UpdateBusinessRequest): UpdateBusinessResult {
        val photoUri = request.businessLogo?.toUri();
        val uploadedUrl = produceUrl(photoUri, "business-logos", awsApi, context)
        return try {
            val response = api.updateBusiness(
                UpdateBusinessRequest(
                    groomerToken = tokenManager.getToken().toString(),
                    businessId = request.businessId,
                    businessGroupId = request.businessGroupId,
                    name = request.name,
                    email = request.email,
                    phoneNumber = request.phoneNumber,
                    addressLine1 = request.addressLine1,
                    addressLine2 = request.addressLine2,
                    city = request.city,
                    postalCode = request.postalCode,
                    state = request.state,
                    country = request.country,
                    businessLogo = uploadedUrl ?: request.businessLogo
                )
            )
            UpdateBusinessResult.Success(response)
        } catch (error: HttpException) {
            Log.d("GROOMER_ERR: ", error.response().toString())
            val errorResponse = parseErrorMessage(error)
            UpdateBusinessResult.Failure(errorResponse)
        } catch (error: IOException) {
            UpdateBusinessResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }


    }

    override suspend fun deleteBusiness(businessId: UUID): DeleteBusinessResult {
        return try {
            val response = api.deleteBusiness(
                DeleteBusinessRequest(
                    businessId,
                    tokenManager.getToken().toString()
                )
            )
            DeleteBusinessResult.Success(response)
        } catch (error: HttpException) {
            Log.d("GROOMER_ERR: ", error.response().toString())
            val errorResponse = parseErrorMessage(error)
            DeleteBusinessResult.Failure(errorResponse)
        } catch (error: IOException) {
            DeleteBusinessResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }


    }
}

