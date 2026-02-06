package id.co.tigabersama.tchat.ui.screen.users

import id.co.tigabersama.tchat.data.remote.response.UserItemResponse

data class UsersState(
    val isLoading: Boolean = false,
    val users: List<UserItemResponse> = emptyList(),
    val error: String? = null
)
