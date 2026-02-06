package id.co.tigabersama.tchat.utils

fun generateRoomId(uid1: String, uid2: String): String {
    return listOf(uid1, uid2).sorted().joinToString("_")
}
