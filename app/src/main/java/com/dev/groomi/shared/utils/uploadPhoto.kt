
package com.dev.groomi.shared.utils

import android.content.Context
import android.net.Uri
import com.dev.groomi.shared.aws.api.AwsApi
import com.dev.groomi.shared.aws.dto.UploadPhotoResponse
import com.dev.groomi.shared.aws.helpers.createImagePart
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.HttpException
import java.io.IOException


sealed interface UploadPhotoResult{
    data class Success(
        val data: UploadPhotoResponse
    ): UploadPhotoResult
    data class Failure(
        val error: String
    ): UploadPhotoResult
}


suspend fun uploadPhoto(
    uri: Uri,
    folderName: String,
    api: AwsApi,
    context: Context
): UploadPhotoResult {
    return try {
        val filePart = createImagePart(context, uri)
        val folder = folderName.toRequestBody(
            "text/plain".toMediaType()
        )

        val response = api.uploadPhoto(filePart, folder)

        UploadPhotoResult.Success(response)

    } catch (error: HttpException) {
        UploadPhotoResult.Failure(parseErrorMessage(error))

    } catch (error: IOException) {
        UploadPhotoResult.Failure(
            "Unable to upload photo. Check your internet connection."
        )
    }
}

suspend fun produceUrl(
    photoUrl: Uri?,
    folderName: String,
    api: AwsApi,
    context: Context
): String? {

    if (photoUrl == null || photoUrl.path.isNullOrBlank()) {
        return null
    }

    return when (
        val result = uploadPhoto(
            uri = photoUrl,
            folderName = folderName,
            api = api,
            context = context
        )
    ) {
        is UploadPhotoResult.Success -> result.data.url

        is UploadPhotoResult.Failure -> null
    }
}
