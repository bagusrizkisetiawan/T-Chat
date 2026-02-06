package id.co.tigabersama.tchat.data.repository

import id.co.tigabersama.tchat.data.remote.api.ApiService
import id.co.tigabersama.tchat.data.remote.response.UserItemResponse

class UserRepository(
    private val api: ApiService
) {

    suspend fun getUsers(): List<UserItemResponse> {
        return api.getUsers().data.items
    }
}
