package id.co.tigabersama.tchat.data.remote.response

data class LoginResponse(
    val data: LoginData,
    val message: String,
    val rc: String,
    val result: String
)
data class LoginData(
    val accessToken: String,
    val refreshToken: String,
    val id: String,
    val username: String,
    val name: String,
    val role: String,
    val status: Int,
    val avatar: String?
)
