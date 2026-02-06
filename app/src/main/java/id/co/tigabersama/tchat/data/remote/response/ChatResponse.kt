package id.co.tigabersama.tchat.data.remote.response

data class ChatResponse(
    val rc: String,
    val result: String,
    val message: String,
    val data: ChatRoomData
)

data class ChatRoomData(
    val room_id: String,
    val name: String,
    val type: String
)
