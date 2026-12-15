package com.dev.groomi.services.repository

import com.dev.groomi.services.api.ServiceApi
import com.dev.groomi.services.dto.create.CreateServiceRequest
import com.dev.groomi.services.dto.delete.DeleteServiceRequest
import com.dev.groomi.services.dto.read.ReadAllServicesRequest
import com.dev.groomi.services.dto.read.ReadServiceRequest
import com.dev.groomi.services.dto.update.UpdateServiceRequest
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import retrofit2.HttpException
import java.io.IOException
import java.math.BigDecimal
import java.util.UUID
import javax.inject.Inject
import kotlin.time.Duration

class ServiceRepository @Inject constructor(
    private val api: ServiceApi,
    private val tokenManager: TokenManager
) : ServiceRepositoryInterface {

    override suspend fun readAllServices(businessId: UUID?): ReadAllServicesResult {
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

    override suspend fun deleteService(serviceId: UUID): DeleteServiceResult {
        return try{
            val response =  api.deleteService(DeleteServiceRequest(serviceId, tokenManager.getToken().toString()))
            DeleteServiceResult.Success(response)
        }catch (error: HttpException){
            DeleteServiceResult.Failure(parseErrorMessage(error))
        } catch (error: IOException){
            DeleteServiceResult.Failure("Network Unavailable. Please try again.")
        }
    }

    override suspend fun readService(serviceId: UUID): ReadServiceResult {
        return try{
            val response =  api.readService(ReadServiceRequest(serviceId, tokenManager.getToken().toString()))
            ReadServiceResult.Success(response)
        }catch (error: HttpException){
            ReadServiceResult.Failure(parseErrorMessage(error))
        } catch (error: IOException){
            ReadServiceResult.Failure("Network unavailable. Please try again.")
        }
    }

    override suspend fun createService(
        businessId: UUID,
        name: String,
        description: String,
        price: String,
        duration: String,
        isActive: Boolean)
    : CreateServiceResult {
        return try{
            val response =  api.createService(CreateServiceRequest(businessId, name, description, price, duration, isActive, tokenManager.getToken().toString()))
            CreateServiceResult.Success(response)
        }catch (error: HttpException){
            CreateServiceResult.Failure(parseErrorMessage(error))
        } catch(error: IOException){
            CreateServiceResult.Failure("Network unavailable. Please try again")
        }
    }

    override suspend fun updateService(
        serviceId: UUID,
        name: String,
        description: String,
        price: String,
        duration: String,
        isActive: Boolean
    ): UpdateServiceResult {
        return try {
            val response =  api.updateService(UpdateServiceRequest(serviceId, name, description, price, duration, isActive,tokenManager.getToken().toString()))
            UpdateServiceResult.Success(response)
        } catch (error: HttpException){
            UpdateServiceResult.Failure(parseErrorMessage(error))
        } catch(error: IOException){
            UpdateServiceResult.Failure("Network unavailable. Please try again.")
        }
    }


}

