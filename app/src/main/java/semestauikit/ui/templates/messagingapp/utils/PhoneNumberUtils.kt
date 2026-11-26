package com.semestalabs.semestauikit.ui.templates.messagingapp.utils


fun onPhoneNumberValueChange(
    otpValue: String,
    digit: String,
    phoneNumberMaxLength: Int = 12
): String {

    return if (otpValue.length > phoneNumberMaxLength) {
        otpValue
    } else {
        otpValue + digit
    }
}

fun getPhoneNumberValue(
    phoneNumberValue: String,
    index: Int
): String {
    return phoneNumberValue.toCharArray().getOrNull(index = index)?.toString() ?: ""
}

fun onPhoneNumberValueRemove(phoneNumberValue: String): String {

    return phoneNumberValue.dropLast(1)
}
