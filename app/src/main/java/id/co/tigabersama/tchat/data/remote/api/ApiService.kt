package id.co.tigabersama.tchat.data.remote.api

import id.co.tigabersama.tchat.data.remote.request.SendChatRequest
import id.co.tigabersama.tchat.data.remote.request.LoginRequest
import id.co.tigabersama.tchat.data.remote.request.RefreshTokenRequest
import id.co.tigabersama.tchat.data.remote.response.ChatDetailResponse
import id.co.tigabersama.tchat.data.remote.response.ChatResponse
import id.co.tigabersama.tchat.data.remote.response.ChatRoomResponse
import id.co.tigabersama.tchat.data.remote.response.ListUserResponse
import id.co.tigabersama.tchat.data.remote.response.LoginResponse
import id.co.tigabersama.tchat.data.remote.response.RefreshTokenResponse
import id.co.tigabersama.tchat.data.remote.response.UserDetailResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @POST("api/v1/users/login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse


    @GET("api/v1/users/list")
    suspend fun getUsers(
    ): ListUserResponse


    @POST("v1/auth/refresh")
    fun refreshToken(
        @Body request: RefreshTokenRequest
    ): Call<RefreshTokenResponse>


    @POST("api/v1/chat/first/{idUser}")
    suspend fun sendChat(
        @Path("idUser") idUserTujuan: String,
        @Body body: SendChatRequest
    ): ChatResponse

    @GET("/api/v1/chat/room")
    suspend fun getChatRooms(): ChatRoomResponse

    @GET("api/v1/chat/room/{chat_room_id}")
    suspend fun getChatRoomMessage(
        @Path("chat_room_id") chatRoomId: String
    ): ChatDetailResponse


    @GET("api/v1/users/detail/{idUser}")
    suspend fun getUserDetail(
        @Path("idUser") idUser: String
    ): UserDetailResponse
}
