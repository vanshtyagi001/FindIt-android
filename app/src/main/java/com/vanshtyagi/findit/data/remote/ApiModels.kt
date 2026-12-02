package com.vanshtyagi.findit.data.remote

import com.google.gson.annotations.SerializedName

data class HealthResponse(
    val status: String,
    val service: String,
    @SerializedName("item_types") val itemTypes: List<String> = emptyList(),
    val thresholds: ThresholdsDto? = null,
    val settings: AppSettingsDto? = null,
    val timestamp: String? = null
)

data class ThresholdsDto(
    val metadata: Double,
    val description: Double,
    val image: Double
)

data class ItemDto(
    val id: Int,
    @SerializedName("reference_id") val referenceId: String? = null,
    val status: String,
    @SerializedName("item_type") val itemType: String,
    val color: String? = null,
    val brand: String? = null,
    val location: String,
    @SerializedName("image_filename") val imageFilename: String,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("ai_description") val aiDescription: String? = null,
    @SerializedName("contact_info") val contactInfo: String,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val timestamp: String? = null
)

data class ItemsListResponse(
    val items: List<ItemDto> = emptyList(),
    val total: Int = 0,
    val limit: Int = 50,
    val offset: Int = 0
)

data class ReportFoundResponse(
    val message: String,
    @SerializedName("ai_warning") val aiWarning: String? = null,
    val item: ItemDto,
    @SerializedName("lost_match_count") val lostMatchCount: Int = 0,
    @SerializedName("lost_matches") val lostMatches: List<MatchResultDto> = emptyList()
)

data class SearchLostResponse(
    @SerializedName("search_description") val searchDescription: String,
    @SerializedName("ai_warning") val aiWarning: String? = null,
    @SerializedName("match_count") val matchCount: Int = 0,
    val matches: List<MatchResultDto> = emptyList(),
    @SerializedName("lost_item") val lostItem: ItemDto? = null
)

data class MatchResultDto(
    val confidence: Double,
    val scores: MatchScoresDto,
    val item: ItemDto
)

data class MatchScoresDto(
    val metadata: Double,
    val description: Double,
    val image: Double,
    val confidence: Double
)

data class AdminLoginRequest(
    val username: String,
    val password: String
)

data class AdminLoginResponse(
    val token: String,
    @SerializedName("expires_in") val expiresIn: Int
)

data class UserDto(
    val id: Int,
    val name: String,
    val email: String,
    @SerializedName("avatar_url") val avatarUrl: String? = null,
    val phone: String? = null,
    val address: String? = null,
    val city: String? = null,
    @SerializedName("alternate_contact") val alternateContact: String? = null,
    @SerializedName("profile_complete") val profileComplete: Boolean = false
)

data class UpdateProfileRequest(
    val name: String,
    val phone: String,
    val address: String,
    val city: String? = null,
    @SerializedName("alternate_contact") val alternateContact: String? = null
)

data class ProfileResponse(
    val message: String? = null,
    val user: UserDto
)

data class UserLoginRequest(
    val email: String,
    val password: String
)

data class UserRegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

data class UserAuthResponse(
    val token: String,
    @SerializedName("expires_in") val expiresIn: Int,
    val user: UserDto
)

data class GoogleLoginRequest(
    @SerializedName("id_token") val idToken: String
)

data class MessageResponse(
    val message: String? = null,
    val error: String? = null
)

data class NotificationDto(
    val id: Int,
    @SerializedName("user_id") val userId: Int,
    @SerializedName("found_item_id") val foundItemId: Int? = null,
    @SerializedName("lost_item_id") val lostItemId: Int? = null,
    val title: String,
    val message: String,
    val confidence: Double? = null,
    @SerializedName("is_read") val isRead: Boolean = false,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("found_item") val foundItem: ItemDto? = null
)

data class NotificationsResponse(
    val notifications: List<NotificationDto> = emptyList(),
    @SerializedName("unread_count") val unreadCount: Int = 0
)

data class ApiErrorResponse(
    val error: String? = null
)

data class ConversationUserDto(
    val id: Int,
    val name: String,
    @SerializedName("avatar_url") val avatarUrl: String? = null
)

data class ChatMessageDto(
    val id: Int,
    @SerializedName("conversation_id") val conversationId: Int,
    @SerializedName("sender_id") val senderId: Int,
    val body: String,
    @SerializedName("is_read") val isRead: Boolean = false,
    @SerializedName("created_at") val createdAt: String? = null
)

data class ConversationDto(
    val id: Int,
    @SerializedName("item_id") val itemId: Int,
    @SerializedName("other_user") val otherUser: ConversationUserDto? = null,
    val item: ItemDto? = null,
    @SerializedName("last_message") val lastMessage: ChatMessageDto? = null,
    @SerializedName("unread_count") val unreadCount: Int = 0,
    @SerializedName("updated_at") val updatedAt: String? = null
)

data class ConversationsResponse(
    val conversations: List<ConversationDto> = emptyList()
)

data class ConversationResponse(
    val conversation: ConversationDto
)

data class MessagesResponse(
    val conversation: ConversationDto? = null,
    val messages: List<ChatMessageDto> = emptyList()
)

data class SendMessageResponse(
    val message: ChatMessageDto
)

data class StartConversationRequest(
    @SerializedName("item_id") val itemId: Int
)

data class SendMessageRequest(
    val body: String
)

data class AppSettingsDto(
    @SerializedName("allow_direct_contact") val allowDirectContact: Boolean = true,
    @SerializedName("allow_direct_chat") val allowDirectChat: Boolean = true,
    @SerializedName("claim_to_admin_active") val claimToAdminActive: Boolean = true
)

data class UpdateAdminSettingsRequest(
    @SerializedName("allow_direct_contact") val allowDirectContact: Boolean,
    @SerializedName("allow_direct_chat") val allowDirectChat: Boolean
)

data class ClaimItemRequest(
    @SerializedName("proof_note") val proofNote: String
)

data class ClaimClaimantDto(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String? = null
)

data class ClaimRequestDto(
    val id: Int,
    @SerializedName("item_id") val itemId: Int,
    @SerializedName("proof_note") val proofNote: String,
    val status: String,
    @SerializedName("admin_note") val adminNote: String? = null,
    @SerializedName("created_at") val createdAt: String? = null,
    val item: ItemDto? = null,
    val claimant: ClaimClaimantDto? = null
)

data class ClaimResponse(
    val message: String,
    val claim: ClaimRequestDto
)

data class AdminClaimsResponse(
    val claims: List<ClaimRequestDto> = emptyList()
)

data class ClaimDecisionRequest(
    val decision: String,
    @SerializedName("admin_note") val adminNote: String? = null
)
