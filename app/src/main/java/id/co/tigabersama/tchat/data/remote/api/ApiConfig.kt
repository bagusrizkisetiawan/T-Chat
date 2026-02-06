package id.co.tigabersama.tchat.data.remote.api

import android.content.Context
import id.co.tigabersama.perisai.data.local.datastore.UserPreference
import id.co.tigabersama.perisai.data.remote.interceptor.AuthInterceptor
import id.co.tigabersama.tchat.utils.dataStore
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiConfig {

    private const val BASE_URL = "https://cluster-2.forgeforce.org/"

    fun provideApiService(context: Context): ApiService {

        val userPreference = UserPreference(context.dataStore)

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)

        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(userPreference))
            .authenticator(
                TokenAuthenticator(
                    userPreference = userPreference,
                    apiService = apiService
                )
            )
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            )
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}

