package id.co.tigabersama.tchat.data.repository

import id.co.tigabersama.perisai.data.local.datastore.UserPreference
import id.co.tigabersama.tchat.data.remote.api.ApiService
import id.co.tigabersama.tchat.data.remote.request.LoginRequest
import id.co.tigabersama.tchat.data.remote.response.LoginResponse

class AuthRepository(
    private val apiService: ApiService,
    private val userPreference: UserPreference
) {

    suspend fun login(
        username: String,
        password: String
    ): Result<LoginResponse> {
        return try {
            val response = apiService.login(
                LoginRequest(username, password)
            )

            // Save Token
            userPreference.saveTokens(
                response.data?.accessToken.toString(),
                response.data?.refreshToken.toString()
            )

            userPreference.saveId(response.data?.id.toString())

            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

//    suspend fun refreshToken(
//        refreshToken: String
//    ): Result<RefreshTokenResponse> {
//        return try {
//            val response = apiService.refreshToken(
//                RefreshTokenRequest(refreshToken)
//            )
//
//            // Save Token
//            userPreference.saveAccessTokens(
//                response.data.accessToken.toString()
//            )
//
//            Result.success(response)
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
}
