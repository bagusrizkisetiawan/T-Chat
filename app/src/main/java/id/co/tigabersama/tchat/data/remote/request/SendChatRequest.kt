package id.co.tigabersama.tchat.data.remote.request

data class SendChatRequest(
    val content: String,
    val is_reply: Int = 0,
    val path: String = "",
    val reply_chat_id: String = "",
    val type: String = "MESSAGE"
)