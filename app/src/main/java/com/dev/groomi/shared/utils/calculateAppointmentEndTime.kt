package com.dev.groomi.shared.utils

import java.util.Calendar
import java.util.Locale

fun calculateAppointmentEndTime(
    startHour: Int,
    startMinute: Int,
    durationMinutes: Int
): String {
    val calendar = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, startHour)
        set(Calendar.MINUTE, startMinute)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)

        add(Calendar.MINUTE, durationMinutes)
    }

    return String.format(
        Locale.getDefault(),
        "%02d:%02d",
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE)
    )
}