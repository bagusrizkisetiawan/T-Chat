package id.co.tigabersama.tchat.data.repository

import id.co.tigabersama.tchat.data.remote.api.ApiService
import id.co.tigabersama.tchat.data.remote.request.SendChatRequest
import id.co.tigabersama.tchat.data.remote.response.MessageResponse
import id.co.tigabersama.tchat.data.remote.response.UserDetailData

class ChatRepository(
    private val apiService: ApiService
) {

    suspend fun sendChat(
        idUserTujuan: String,
        content: String
    ) = apiService.sendChat(
        idUserTujuan,
        SendChatRequest(
            content = content,
            is_reply = 0,
            path = "",
            reply_chat_id = "",
            type = "MESSAGE"
        )
    )

    suspend fun getChatRoom(chatRoomId: String): List<MessageResponse> {
        return apiService.getChatRoomMessage(chatRoomId).data.messages
    }

    suspend fun getUserDetail(idUser: String): UserDetailData {
        return apiService.getUserDetail(idUser).data
    }
}
