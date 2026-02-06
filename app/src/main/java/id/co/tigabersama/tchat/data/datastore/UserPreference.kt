package id.co.tigabersama.perisai.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class UserPreference(
    private val dataStore: DataStore<Preferences>
) {

    companion object {
        val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")
        val REFRESH_TOKEN_KEY = stringPreferencesKey("refresh_token")

        val MY_ID = stringPreferencesKey("my_id")
    }

    // ===== SAVE =====
    suspend fun saveTokens(
        accessToken: String,
        refreshToken: String
    ) {
        dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN_KEY] = accessToken
            prefs[REFRESH_TOKEN_KEY] = refreshToken
        }
    }

    suspend fun saveId(
        id: String
    ) {
        dataStore.edit { prefs ->
            prefs[MY_ID] = id
        }
    }

    suspend fun saveAccessToken(accessToken: String) {
        dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN_KEY] = accessToken
        }
    }

    // ===== GET (SUSPEND) =====
    suspend fun getAccessToken(): String? {
        return dataStore.data.first()[ACCESS_TOKEN_KEY]
    }

    suspend fun getRefreshToken(): String? {
        return dataStore.data.first()[REFRESH_TOKEN_KEY]
    }

    suspend fun getMyId(): String? {
        return dataStore.data.first()[MY_ID]
    }

    // ===== BLOCKING (UNTUK INTERCEPTOR & AUTHENTICATOR) =====
    fun getAccessTokenBlocking(): String? = runBlocking {
        getAccessToken()
    }

    fun getRefreshTokenBlocking(): String? = runBlocking {
        getRefreshToken()
    }

    fun saveAccessTokenBlocking(token: String) = runBlocking {
        saveAccessToken(token)
    }

    // ===== CLEAR =====
    suspend fun clearTokens() {
        dataStore.edit { prefs ->
            prefs.remove(ACCESS_TOKEN_KEY)
            prefs.remove(REFRESH_TOKEN_KEY)
        }
    }
}
