package id.co.tigabersama.tchat.ui.screen.login

import id.co.tigabersama.tchat.data.remote.response.LoginResponse

data class LoginState(
    val isLoading: Boolean = false,
    val data: LoginResponse? = null,
    val error: String? = null,
    val isLoggedIn: Boolean = false
)

