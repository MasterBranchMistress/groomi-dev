package com.semestalabs.semestauikit.utils

import java.text.SimpleDateFormat
import java.util.*


fun formatDateFromString(
    dateString: String,
    inputPattern: String,
    outputPattern: String = "dd MMM yyyy"): String {

    val inputFormatter = SimpleDateFormat(inputPattern, Locale.getDefault())
    val outputFormatter = SimpleDateFormat(outputPattern, Locale.getDefault())

    val parsedDate: Date = inputFormatter.parse(dateString) ?: return "Invalid Date"
    return outputFormatter.format(parsedDate)

}