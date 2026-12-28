package com.dev.groomi.auth.dto.delete_account

import java.util.UUID

data class DeleteAccountRequest(
    val groomerId: UUID,
    val groomerToken: String
) {
}