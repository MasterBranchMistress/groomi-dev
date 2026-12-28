package com.dev.groomi.auth.repository.account_deletion

import com.dev.groomi.auth.api.AuthenticationApi
import com.dev.groomi.auth.dto.delete_account.DeleteAccountRequest
import com.dev.groomi.shared.local.auth.TokenManager
import com.dev.groomi.shared.utils.parseErrorMessage
import retrofit2.HttpException
import java.io.IOException
import java.util.UUID
import javax.inject.Inject

class AccountDeletionRepository @Inject constructor(
    private val api: AuthenticationApi,
    private val tokenManager: TokenManager
) : AccountDeletionRepositoryInterface {

    override suspend fun deleteAccount(
        groomerId: UUID,
    ): DeleteAccountResult {
        return try {
            val response = api.deleteAccount(
                DeleteAccountRequest(
                    groomerId,
                    tokenManager.getToken().toString()
                )
            )
            DeleteAccountResult.Success(response)
        } catch (error: HttpException) {
            val errorResponse = parseErrorMessage(error)
            DeleteAccountResult.Failure(errorResponse)
        } catch (error: IOException) {
            DeleteAccountResult.Failure(
                "Network Unavailable. Check your internet connection and try again."
            )
        }
    }
}

