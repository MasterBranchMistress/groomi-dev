package com.dev.groomi.shared.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
fun LocalDateTime.toDisplayTime(): String {
    return format(DateTimeFormatter.ofPattern("h:mm a"))
}
@RequiresApi(Build.VERSION_CODES.O)
fun LocalDateTime.toDisplayDate(): String {
    return format(DateTimeFormatter.ofPattern("MMM d, yyyy"))
}