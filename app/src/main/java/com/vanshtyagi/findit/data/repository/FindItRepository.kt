package com.vanshtyagi.findit.data.repository

import com.google.gson.Gson
import com.vanshtyagi.findit.data.remote.AdminClaimsResponse
import com.vanshtyagi.findit.data.remote.AdminLoginRequest
import com.vanshtyagi.findit.data.remote.AdminLoginResponse
import com.vanshtyagi.findit.data.remote.ApiErrorResponse
import com.vanshtyagi.findit.data.remote.AppSettingsDto
import com.vanshtyagi.findit.data.remote.ClaimDecisionRequest
import com.vanshtyagi.findit.data.remote.ClaimItemRequest
import com.vanshtyagi.findit.data.remote.ClaimResponse
import com.vanshtyagi.findit.data.remote.ConversationResponse
import com.vanshtyagi.findit.data.remote.ConversationsResponse
import com.vanshtyagi.findit.data.remote.FindItApiService
import com.vanshtyagi.findit.data.remote.GoogleLoginRequest
import com.vanshtyagi.findit.data.remote.HealthResponse
import com.vanshtyagi.findit.data.remote.ItemsListResponse
import com.vanshtyagi.findit.data.remote.MessageResponse
import com.vanshtyagi.findit.data.remote.MessagesResponse
import com.vanshtyagi.findit.data.remote.NotificationsResponse
import com.vanshtyagi.findit.data.remote.ProfileResponse
import com.vanshtyagi.findit.data.remote.ReportFoundResponse
import com.vanshtyagi.findit.data.remote.RetrofitClient
import com.vanshtyagi.findit.data.remote.SearchLostResponse
import com.vanshtyagi.findit.data.remote.SendMessageRequest
import com.vanshtyagi.findit.data.remote.SendMessageResponse
import com.vanshtyagi.findit.data.remote.StartConversationRequest
import com.vanshtyagi.findit.data.remote.UpdateAdminSettingsRequest
import com.vanshtyagi.findit.data.remote.UpdateProfileRequest
import com.vanshtyagi.findit.data.remote.UserAuthResponse
import com.vanshtyagi.findit.data.remote.UserLoginRequest
import com.vanshtyagi.findit.data.remote.UserRegisterRequest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Response
import java.io.File

class FindItRepository(
    private val api: FindItApiService = RetrofitClient.api
) {
    private val gson = Gson()
    private val textPlain = "text/plain".toMediaType()
    private val imageJpeg = "image/jpeg".toMediaType()

    suspend fun checkHealth(): Result<HealthResponse> = safeCall {
        api.getHealth()
    }

    suspend fun listItems(
        status: String? = "found",
        itemType: String? = null,
        limit: Int = 50,
        offset: Int = 0
    ): Result<ItemsListResponse> = safeCall {
        api.listItems(status = status, itemType = itemType, limit = limit, offset = offset)
    }

    suspend fun reportFound(
        token: String?,
        imageFile: File,
        itemType: String,
        location: String,
        contactInfo: String,
        color: String?,
        brand: String?,
        description: String?,
        latitude: Double? = null,
        longitude: Double? = null
    ): Result<ReportFoundResponse> = safeCall {
        val imagePart = MultipartBody.Part.createFormData(
            "item_image",
            imageFile.name,
            imageFile.asRequestBody(imageJpeg)
        )
        api.reportFound(
            bearerToken = token?.let { "Bearer $it" },
            itemImage = imagePart,
            itemType = itemType.trim().toRequestBody(textPlain),
            location = location.trim().toRequestBody(textPlain),
            contactInfo = contactInfo.trim().toRequestBody(textPlain),
            color = color?.trim()?.takeIf { it.isNotEmpty() }?.toRequestBody(textPlain),
            brand = brand?.trim()?.takeIf { it.isNotEmpty() }?.toRequestBody(textPlain),
            description = description?.trim()?.takeIf { it.isNotEmpty() }?.toRequestBody(textPlain),
            latitude = latitude?.toString()?.toRequestBody(textPlain),
            longitude = longitude?.toString()?.toRequestBody(textPlain)
        )
    }

    suspend fun searchLost(
        token: String?,
        imageFile: File,
        itemType: String,
        location: String,
        color: String?,
        brand: String?,
        description: String?,
        latitude: Double? = null,
        longitude: Double? = null
    ): Result<SearchLostResponse> = safeCall {
        val imagePart = MultipartBody.Part.createFormData(
            "item_image",
            imageFile.name,
            imageFile.asRequestBody(imageJpeg)
        )
        api.searchLost(
            bearerToken = token?.let { "Bearer $it" },
            itemImage = imagePart,
            itemType = itemType.trim().toRequestBody(textPlain),
            location = location.trim().toRequestBody(textPlain),
            color = color?.trim()?.takeIf { it.isNotEmpty() }?.toRequestBody(textPlain),
            brand = brand?.trim()?.takeIf { it.isNotEmpty() }?.toRequestBody(textPlain),
            description = description?.trim()?.takeIf { it.isNotEmpty() }?.toRequestBody(textPlain),
            latitude = latitude?.toString()?.toRequestBody(textPlain),
            longitude = longitude?.toString()?.toRequestBody(textPlain)
        )
    }

    suspend fun userRegister(name: String, email: String, password: String): Result<UserAuthResponse> = safeCall {
        api.userRegister(UserRegisterRequest(name.trim(), email.trim(), password))
    }

    suspend fun userLogin(email: String, password: String): Result<UserAuthResponse> = safeCall {
        api.userLogin(UserLoginRequest(email.trim(), password))
    }

    suspend fun googleLogin(idToken: String): Result<UserAuthResponse> = safeCall {
        api.googleLogin(GoogleLoginRequest(idToken))
    }

    suspend fun updateProfile(
        token: String,
        name: String,
        phone: String,
        address: String,
        city: String,
        alternateContact: String
    ): Result<ProfileResponse> = safeCall {
        api.updateProfile(
            "Bearer $token",
            UpdateProfileRequest(
                name = name.trim(),
                phone = phone.trim(),
                address = address.trim(),
                city = city.trim().ifEmpty { null },
                alternateContact = alternateContact.trim().ifEmpty { null }
            )
        )
    }

    suspend fun adminLogin(username: String, password: String): Result<AdminLoginResponse> = safeCall {
        api.adminLogin(AdminLoginRequest(username.trim(), password))
    }

    suspend fun deleteItem(token: String, itemId: Int): Result<MessageResponse> = safeCall {
        api.deleteItem("Bearer $token", itemId)
    }

    suspend fun clearAllItems(token: String): Result<MessageResponse> = safeCall {
        api.clearAllItems("Bearer $token")
    }

    suspend fun getNotifications(token: String): Result<NotificationsResponse> = safeCall {
        api.getNotifications("Bearer $token")
    }

    suspend fun markNotificationRead(token: String, notifId: Int): Result<MessageResponse> = safeCall {
        api.markNotificationRead("Bearer $token", notifId)
    }

    suspend fun markAllNotificationsRead(token: String): Result<MessageResponse> = safeCall {
        api.markAllNotificationsRead("Bearer $token")
    }

    suspend fun getMyItems(token: String, status: String? = null): Result<ItemsListResponse> = safeCall {
        api.getMyItems("Bearer $token", status)
    }

    suspend fun startOrGetConversation(token: String, itemId: Int): Result<ConversationResponse> = safeCall {
        api.startOrGetConversation("Bearer $token", StartConversationRequest(itemId))
    }

    suspend fun getConversations(token: String): Result<ConversationsResponse> = safeCall {
        api.getConversations("Bearer $token")
    }

    suspend fun getMessages(token: String, convId: Int): Result<MessagesResponse> = safeCall {
        api.getMessages("Bearer $token", convId)
    }

    suspend fun sendMessage(token: String, convId: Int, body: String): Result<SendMessageResponse> = safeCall {
        api.sendMessage("Bearer $token", convId, SendMessageRequest(body))
    }

    suspend fun getAppSettings(): Result<AppSettingsDto> = safeCall {
        api.getAppSettings()
    }

    suspend fun updateAdminSettings(
        token: String,
        allowDirectContact: Boolean,
        allowDirectChat: Boolean
    ): Result<AppSettingsDto> = safeCall {
        api.updateAdminSettings(
            "Bearer $token",
            UpdateAdminSettingsRequest(allowDirectContact, allowDirectChat)
        )
    }

    suspend fun claimItem(token: String, itemId: Int, proofNote: String): Result<ClaimResponse> = safeCall {
        api.claimItem("Bearer $token", itemId, ClaimItemRequest(proofNote))
    }

    suspend fun getAdminClaims(token: String): Result<AdminClaimsResponse> = safeCall {
        api.getAdminClaims("Bearer $token")
    }

    suspend fun decideClaim(
        token: String,
        claimId: Int,
        decision: String,
        adminNote: String? = null
    ): Result<ClaimResponse> = safeCall {
        api.decideClaim("Bearer $token", claimId, ClaimDecisionRequest(decision, adminNote))
    }

    private suspend fun <T> safeCall(block: suspend () -> Response<T>): Result<T> {
        return try {
            val response = block()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(IllegalStateException("Empty response from server."))
                }
            } else {
                val errorJson = response.errorBody()?.string()
                val parsedMsg = try {
                    gson.fromJson(errorJson, ApiErrorResponse::class.java)?.error
                } catch (_: Exception) {
                    null
                }
                Result.failure(
                    Exception(parsedMsg ?: "Request failed (${response.code()})")
                )
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
