package com.dev.groomi.employees.repository

import coil.network.HttpException
import com.dev.groomi.employees.api.EmployeeApi
import com.dev.groomi.employees.dto.read.ReadEmployeeRequest
import com.dev.groomi.employees.dto.read.ReadEmployeeResponse
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import okio.IOException
import java.util.UUID
import javax.inject.Inject

class EmployeeRepository @Inject constructor(
    private val api: EmployeeApi,
    private val tokenManager: TokenManager
) : EmployeeRepositoryInterface {
    override suspend fun onReadEmployee(
        userId: UUID,
        groomerToken: String
    ): ReadEmployeeResult {
        return try{
            val response = api.readEmployee(ReadEmployeeRequest( userId, tokenManager.getToken().toString()));
            ReadEmployeeResult.Success(response)
        } catch (error: HttpException){
            ReadEmployeeResult.Failure(error.message.toString())
        } catch (e: IOException){
            ReadEmployeeResult.Failure("Network unavailable. Please check internet connection and try again.")
        }
    }
}

