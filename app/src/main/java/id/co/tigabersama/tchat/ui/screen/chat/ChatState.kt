package id.co.tigabersama.tchat.ui.screen.chat

import id.co.tigabersama.tchat.data.remote.response.MessageResponse
import id.co.tigabersama.tchat.data.remote.response.UserDetailData

data class ChatState(
    val isLoading: Boolean = false,
    val roomId: String? = null,
    val messages: List<MessageResponse> = emptyList(),
    var userDetailData: UserDetailData? = null,
    val error: String? = null
)