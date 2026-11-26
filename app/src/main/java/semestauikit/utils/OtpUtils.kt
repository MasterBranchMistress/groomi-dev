package com.semestalabs.semestauikit.utils


fun onOtpValueChange(
    otpValue: String,
    digit: String,
    otpMaxLength: Int = 6
): String {

    return if (otpValue.length >= otpMaxLength) {
        otpValue
    } else {
        otpValue + digit
    }
}

fun getOtpValue(
    otpValue: String,
    index: Int
): String {
    return otpValue.toCharArray().getOrNull(index = index)?.toString() ?: ""
}

fun onOtpValueRemove(otpValue: String): String {

    return otpValue.dropLast(1)
}
