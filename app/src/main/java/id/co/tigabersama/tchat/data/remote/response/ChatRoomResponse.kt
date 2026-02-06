package id.co.tigabersama.tchat.data.remote.response

data class ChatRoomResponse(
    val data: List<ChatRoomItemResponse>,
    val message: String,
    val rc: String,
    val result: String
)

data class ChatRoomItemResponse(
    val id: String,
    val name: String,
    val room_id: String,
    val online: Boolean,
    val type: String,
    val unread: Int,
    val avatar: String?,
    val last_message: LastMessageResponse?
)

data class LastMessageResponse(
    val id: String,
    val content: String,
    val timestamp: String,
    val sender_id: String,
    val status: String,
    val user: UserResponse?
)

data class UserResponse(
    val id: String,
    val name: String,
    val avatar: String?,
    val online: Boolean
)
