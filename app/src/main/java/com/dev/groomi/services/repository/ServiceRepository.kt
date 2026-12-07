package com.dev.groomi.services.repository

import com.dev.groomi.services.api.ServiceApi
import com.dev.groomi.services.dto.read.ReadAllServicesRequest
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class ServiceRepository @Inject constructor(
    private val api: ServiceApi,
    private val tokenManager: TokenManager
) : ServiceRepositoryInterface {

    override suspend fun readAllServices(businessId: UUID): ReadAllServicesResult {
        return try {
            val response = api.readAllServices(
                ReadAllServicesRequest(
                    businessId,
                    tokenManager.getToken().toString()
                )
            );
            ReadAllServicesResult.Success(response)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            ReadAllServicesResult.Failure(errorResponse)
        } catch (error: IOException) {
            ReadAllServicesResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }
}

