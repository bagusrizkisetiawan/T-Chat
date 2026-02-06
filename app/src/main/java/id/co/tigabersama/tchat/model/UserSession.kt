package id.co.tigabersama.tchat.model

data class UserSession(
    val uid: String = "",
    val username: String = "",
    val name: String = "",
    val isLoggedIn: Boolean = false,
    val isLoaded: Boolean = false
)