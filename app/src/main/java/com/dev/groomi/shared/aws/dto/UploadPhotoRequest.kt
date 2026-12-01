package com.dev.groomi.shared.aws.dto

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Multipart


data class UploadPhotoRequest(val file: MultipartBody.Part, val folder: RequestBody)