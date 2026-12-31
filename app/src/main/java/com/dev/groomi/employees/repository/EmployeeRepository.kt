package com.dev.groomi.employees.repository

import android.content.Context
import androidx.core.net.toUri
import coil.network.HttpException
import com.dev.groomi.appointment.repository.CreateAppointmentResult
import com.dev.groomi.employees.api.EmployeeApi
import com.dev.groomi.employees.dto.create.CreateEmployeeRequest
import com.dev.groomi.employees.dto.create.CreateEmployeeResponse
import com.dev.groomi.employees.dto.delete.DeleteEmployeeRequest
import com.dev.groomi.employees.dto.read.ReadEmployeeRequest
import com.dev.groomi.employees.dto.read.ReadEmployeeResponse
import com.dev.groomi.employees.dto.update.UpdateEmployeeRequest
import com.dev.groomi.shared.aws.api.AwsApi
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import com.dev.groomi.shared.utils.produceUrl
import dagger.hilt.android.qualifiers.ApplicationContext
import okio.IOException
import java.util.UUID
import javax.inject.Inject

class EmployeeRepository @Inject constructor(
    private val api: EmployeeApi,
    private val tokenManager: TokenManager,
    private val awsApi: AwsApi,
    @param:ApplicationContext private val context: Context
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

    override suspend fun onUpdateEmployee(
        request: UpdateEmployeeRequest
    ): UpdateEmployeeResult {
        return try{
            val request = UpdateEmployeeRequest(
                request.employeeId,
                request.firstName,
                request.lastName,
                request.email,
                request.phoneNumber,
                request.businessId,
                request.userType,
                tokenManager.getToken().toString()
            )
            val response = api.updateEmployee(request);
            UpdateEmployeeResult.Success(response)
        } catch (error: HttpException){
            UpdateEmployeeResult.Failure(error.message.toString())
        } catch (e: IOException){
            UpdateEmployeeResult.Failure("Network unavailable. Please check internet connection and try again.")
        }
    }

    override suspend fun onDeleteEmployee(request: DeleteEmployeeRequest): DeleteEmployeeResult {
        return try{
            val request = DeleteEmployeeRequest(
                request.userId,
                tokenManager.getToken().toString()
            )
            val response =  api.deleteEmployee(request)
            DeleteEmployeeResult.Success(response)
        } catch (error: HttpException){
            DeleteEmployeeResult.Failure(error.message.toString())
        } catch (e: IOException){
            DeleteEmployeeResult.Failure("Network unavailable. Please check internet connection and try again.")
        }


    }

    override suspend fun onCreateEmployee(request: CreateEmployeeRequest): CreateEmployeeResult {
        val photoUri = request.photoUrl?.toUri();
        val uploadedUrl = produceUrl(photoUri, "employee-profile-photods", awsApi, context)
        return try{
            val request = CreateEmployeeRequest(
                request.firstName,
                request.lastName,
                request.email,
                request.phoneNumber,
                uploadedUrl,
                request.businessId,
                request.userType,
               tokenManager.getToken().toString()
            )
            val response =  api.createEmployee(request);
            CreateEmployeeResult.Success(response)
        } catch (error: HttpException){
            CreateEmployeeResult.Failure(error.message.toString())
        } catch (e: IOException){
            CreateEmployeeResult.Failure("Network unavailable. Please check internet connection and try again.")
        }


    }
}

