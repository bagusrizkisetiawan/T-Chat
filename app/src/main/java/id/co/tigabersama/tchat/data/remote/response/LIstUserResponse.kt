package id.co.tigabersama.tchat.data.remote.response

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class ListUserResponse(
    val data: UserPage,
    val message: String,
    val rc: String,
    val result: String
)
data class UserPage(
    val currentPage: Int,
    val totalItems: Int,
    val totalPages: Int,
    val items: List<UserItemResponse>
)

@Parcelize
data class UserItemResponse(
    val id: String,
    val username: String,
    val name: String,
    val role: String,
    val status: Int,
    val avatar: String?,
    val created_at: String?,
    val updated_at: String?
): Parcelable
