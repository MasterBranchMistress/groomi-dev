package com.dev.groomi.shared.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
fun String?.toLocalDateTimeOrNull(): LocalDateTime? {
    if (this.isNullOrBlank()) return null

    return runCatching {
        LocalDateTime.parse(this)
    }.recoverCatching {
        LocalDateTime.parse(
            this,
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        )
    }.getOrNull()
}