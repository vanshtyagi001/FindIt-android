package com.vanshtyagi.findit.data.remote

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface FindItApiService {

    @GET("health")
    suspend fun getHealth(): Response<HealthResponse>

    @GET("items")
    suspend fun listItems(
        @Query("status") status: String? = null,
        @Query("item_type") itemType: String? = null,
        @Query("limit") limit: Int = 50,
        @Query("offset") offset: Int = 0
    ): Response<ItemsListResponse>

    @Multipart
    @POST("report-found")
    suspend fun reportFound(
        @Header("Authorization") bearerToken: String? = null,
        @Part itemImage: MultipartBody.Part,
        @Part("item_type") itemType: RequestBody,
        @Part("location") location: RequestBody,
        @Part("contact_info") contactInfo: RequestBody,
        @Part("color") color: RequestBody? = null,
        @Part("brand") brand: RequestBody? = null,
        @Part("description") description: RequestBody? = null,
        @Part("latitude") latitude: RequestBody? = null,
        @Part("longitude") longitude: RequestBody? = null
    ): Response<ReportFoundResponse>

    @Multipart
    @POST("search-lost")
    suspend fun searchLost(
        @Header("Authorization") bearerToken: String? = null,
        @Part itemImage: MultipartBody.Part,
        @Part("item_type") itemType: RequestBody,
        @Part("location") location: RequestBody,
        @Part("color") color: RequestBody? = null,
        @Part("brand") brand: RequestBody? = null,
        @Part("description") description: RequestBody? = null,
        @Part("latitude") latitude: RequestBody? = null,
        @Part("longitude") longitude: RequestBody? = null
    ): Response<SearchLostResponse>

    @POST("auth/register")
    suspend fun userRegister(
        @Body body: UserRegisterRequest
    ): Response<UserAuthResponse>

    @POST("auth/login")
    suspend fun userLogin(
        @Body body: UserLoginRequest
    ): Response<UserAuthResponse>

    @POST("auth/google")
    suspend fun googleLogin(
        @Body body: GoogleLoginRequest
    ): Response<UserAuthResponse>

    @PUT("auth/profile")
    suspend fun updateProfile(
        @Header("Authorization") bearerToken: String,
        @Body body: UpdateProfileRequest
    ): Response<ProfileResponse>

    @POST("admin/login")
    suspend fun adminLogin(
        @Body body: AdminLoginRequest
    ): Response<AdminLoginResponse>

    @DELETE("admin/items/{itemId}")
    suspend fun deleteItem(
        @Header("Authorization") bearerToken: String,
        @Path("itemId") itemId: Int
    ): Response<MessageResponse>

    @POST("admin/clear-all")
    suspend fun clearAllItems(
        @Header("Authorization") bearerToken: String
    ): Response<MessageResponse>

    @GET("notifications")
    suspend fun getNotifications(
        @Header("Authorization") bearerToken: String
    ): Response<NotificationsResponse>

    @POST("notifications/{notifId}/read")
    suspend fun markNotificationRead(
        @Header("Authorization") bearerToken: String,
        @Path("notifId") notifId: Int
    ): Response<MessageResponse>

    @POST("notifications/read-all")
    suspend fun markAllNotificationsRead(
        @Header("Authorization") bearerToken: String
    ): Response<MessageResponse>

    @GET("my-items")
    suspend fun getMyItems(
        @Header("Authorization") bearerToken: String,
        @Query("status") status: String? = null
    ): Response<ItemsListResponse>

    @POST("conversations")
    suspend fun startOrGetConversation(
        @Header("Authorization") bearerToken: String,
        @Body body: StartConversationRequest
    ): Response<ConversationResponse>

    @GET("conversations")
    suspend fun getConversations(
        @Header("Authorization") bearerToken: String
    ): Response<ConversationsResponse>

    @GET("conversations/{convId}/messages")
    suspend fun getMessages(
        @Header("Authorization") bearerToken: String,
        @Path("convId") convId: Int
    ): Response<MessagesResponse>

    @POST("conversations/{convId}/messages")
    suspend fun sendMessage(
        @Header("Authorization") bearerToken: String,
        @Path("convId") convId: Int,
        @Body body: SendMessageRequest
    ): Response<SendMessageResponse>

    @GET("settings")
    suspend fun getAppSettings(): Response<AppSettingsDto>

    @PUT("admin/settings")
    suspend fun updateAdminSettings(
        @Header("Authorization") bearerToken: String,
        @Body body: UpdateAdminSettingsRequest
    ): Response<AppSettingsDto>

    @POST("items/{itemId}/claim")
    suspend fun claimItem(
        @Header("Authorization") bearerToken: String,
        @Path("itemId") itemId: Int,
        @Body body: ClaimItemRequest
    ): Response<ClaimResponse>

    @GET("admin/claims")
    suspend fun getAdminClaims(
        @Header("Authorization") bearerToken: String
    ): Response<AdminClaimsResponse>

    @POST("admin/claims/{claimId}/decision")
    suspend fun decideClaim(
        @Header("Authorization") bearerToken: String,
        @Path("claimId") claimId: Int,
        @Body body: ClaimDecisionRequest
    ): Response<ClaimResponse>
}
