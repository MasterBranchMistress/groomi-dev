package com.dev.groomi.auth.repository.account_deletion

import com.dev.groomi.auth.dto.delete_account.DeleteAccountRequest
import com.dev.groomi.auth.dto.delete_account.DeleteAccountResponse
import com.dev.groomi.business.dto.delete.DeleteBusinessResponse
import com.dev.groomi.shared.network.ApiResponse
import java.util.UUID

sealed interface DeleteAccountResult {
    data class Success(val data: ApiResponse<DeleteAccountResponse>) : DeleteAccountResult
    data class Failure(val error: String) : DeleteAccountResult
}

interface AccountDeletionRepositoryInterface {
    suspend fun deleteAccount(groomerId: UUID): DeleteAccountResult
}