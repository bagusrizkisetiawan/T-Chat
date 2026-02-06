package id.co.tigabersama.tchat.ui.screen.home

import id.co.tigabersama.tchat.data.remote.response.ChatRoomItemResponse

data class HomeState (
    val isLoading: Boolean = false,
    val rooms: List<ChatRoomItemResponse> = emptyList(),
    val error: String? = null
)
