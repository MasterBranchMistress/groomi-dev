package com.dev.groomi.user.repository

import android.content.Context
import androidx.core.net.toUri
import com.dev.groomi.auth.api.AuthenticationApi
import com.dev.groomi.shared.aws.api.AwsApi
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import com.dev.groomi.shared.utils.produceUrl
import com.dev.groomi.user.api.UserApi
import com.dev.groomi.user.dto.change_password.LoggedInPasswordChangeRequest
import com.dev.groomi.user.dto.update.UpdateUserRequest
import dagger.hilt.android.qualifiers.ApplicationContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val api: UserApi,
    private val authenticationApi: AuthenticationApi,
    private val tokenManager: TokenManager,
    private val awsApi: AwsApi,
    @param:ApplicationContext private val context: Context
) : UserRepositoryInterface {

    override suspend fun updateUser(
request: UpdateUserRequest
    ): UpdateUserResult {
        val photoUri = request.photoUrl?.toUri();
        val uploadedUrl = produceUrl(photoUri, "groomer-profile-photo", awsApi, context)
        return try {
            val request = UpdateUserRequest(
                userId = request.userId,
                firstName = request.firstName,
                lastName = request.lastName,
                email = request.email,
                phoneNumber = request.phoneNumber,
                photoUrl = uploadedUrl.toString(),
                groomerToken = tokenManager.getToken().toString()
            );
            val response = api.updateUser(request)
            UpdateUserResult.Success(response.data)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            UpdateUserResult.Failure(errorResponse)
        } catch (error: IOException) {
            UpdateUserResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }

    override suspend fun changePassword(request: LoggedInPasswordChangeRequest): ChangePasswordResult {
        return try{
            val request = LoggedInPasswordChangeRequest(
                request.currentPassword,
                request.newPassword,
                request.confirmPassword,
                tokenManager.getToken().toString()
            )
            val response = authenticationApi.changePasswordWhileLoggedIn(request)
            return ChangePasswordResult.Success(response)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            ChangePasswordResult.Failure(errorResponse)
        } catch (error: IOException) {
            ChangePasswordResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }


    }
}

