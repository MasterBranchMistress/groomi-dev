package com.semestalabs.semestauikit.utils

fun convertNumberToReadableFormat(number: Int): String {
    return if (number > 1000) {
        val thousands = number / 1000
        val hundreds = (number % 1000) / 100
        "${thousands}.${hundreds}k"
    } else {
        "$number"
    }
}