package com.dev.groomi.shared.aws.api

import com.dev.groomi.shared.aws.dto.UploadPhotoResponse
import com.dev.groomi.shared.network.ApiResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface AwsApi {

    @Multipart
    @POST("media/upload-photo")
    suspend fun uploadPhoto(
        @Part file: MultipartBody.Part,
        @Part("folder") folder: RequestBody
    ): UploadPhotoResponse
}