package id.co.tigabersama.tchat.data.remote.api

import id.co.tigabersama.perisai.data.local.datastore.UserPreference
import id.co.tigabersama.tchat.data.remote.request.RefreshTokenRequest
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

class TokenAuthenticator(
    private val userPreference: UserPreference,
    private val apiService: ApiService
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {

        // stop infinite loop
        if (responseCount(response) >= 2) return null

        val refreshToken = userPreference.getRefreshTokenBlocking()
            ?: return null

        return try {
            val refreshResponse = apiService
                .refreshToken(RefreshTokenRequest(refreshToken))
                .execute()

            if (!refreshResponse.isSuccessful) return null

            val newAccessToken =
                refreshResponse.body()?.data?.accessToken ?: return null

            // simpan token baru
            userPreference.saveAccessTokenBlocking(newAccessToken)

            // ulangi request lama
            response.request.newBuilder()
                .header("Authorization", "Bearer $newAccessToken")
                .build()

        } catch (e: Exception) {
            null
        }
    }

    private fun responseCount(response: Response): Int {
        var count = 1
        var prior = response.priorResponse
        while (prior != null) {
            count++
            prior = prior.priorResponse
        }
        return count
    }
}
