package com.dev.groomi.shared.aws.helpers

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

    fun createImagePart(
        context: Context,
        uri: Uri
    ): MultipartBody.Part {

        val contentResolver = context.contentResolver

        val mimeType = contentResolver.getType(uri)
            ?: "application/octet-stream"

        val bytes = contentResolver.openInputStream(uri)?.use {
            it.readBytes()
        } ?: throw IOException("Unable to read image")

        val requestBody = bytes.toRequestBody(mimeType.toMediaType())

        return MultipartBody.Part.createFormData(
            "file",
            "profile-photo.jpg",
            requestBody
        )
    }
