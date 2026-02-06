package id.co.tigabersama.tchat.data.repository

import id.co.tigabersama.tchat.data.remote.api.ApiService

class HomeRepository(
    private val apiService: ApiService
) {
    suspend fun getChatRooms() = apiService.getChatRooms()
}
