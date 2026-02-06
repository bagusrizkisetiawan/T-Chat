package id.co.tigabersama.tchat.data.remote.response

import id.co.tigabersama.tchat.model.Message

data class RefreshTokenResponse (
    val message: String,
    val data: RefreshTokenData
)

data class RefreshTokenData (
    val accessToken: String,
)
