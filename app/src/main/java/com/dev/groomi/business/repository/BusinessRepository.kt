package com.dev.groomi.business.repository

import android.util.Log
import com.dev.groomi.business.api.BusinessApi
import com.dev.groomi.business.dto.read.ReadGroomerDropdownOptionsRequest
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class BusinessRepository @Inject constructor(
    private val api: BusinessApi,
    private  val tokenManager: TokenManager
) : BusinessRepositoryInterface {

    override suspend fun readGroomerDropdownOptions(businessGroupId: UUID?
    ): ReadGroomerDropdownResult {
        return try {
            val response = api.readGroomerDropdownOptions(
                ReadGroomerDropdownOptionsRequest(businessGroupId, tokenManager.getToken().toString())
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
}

