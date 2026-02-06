package id.co.tigabersama.tchat.data.remote.response

data class UserDetailResponse(
    val data: UserDetailData,
    val message: String,
    val rc: String,
    val result: String
)

data class UserDetailData(
    val id: String,
    val name: String,
    val username: String,
    val avatar: String?,
    val online: Boolean,
    val role: String,
    val status: Int,
    val createdAt: String,
    val updatedAt: String
)
