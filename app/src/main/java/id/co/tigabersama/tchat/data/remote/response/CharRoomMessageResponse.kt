package id.co.tigabersama.tchat.data.remote.response

data class ChatDetailResponse(
    val data: ChatDetailData
)

data class ChatDetailData(
    val messages: List<MessageResponse>,
    val room: RoomResponse
)
data class RoomResponse(
    val chat_room_id: String,
    val name: String,
    val unread: Int
)

data class MessageResponse(
    val id: String,
    val chat_room_id: String,
    val content: String,
    val sender_id: String,
    val status: String,
    val timestamp: String,
    val type: String
)
