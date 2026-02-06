package id.co.tigabersama.tchat.utils

import java.text.SimpleDateFormat
import java.util.*

fun String?.toTimeLabel(): String {
    if (this.isNullOrEmpty()) return ""

    return try {
        val inputFormat = SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ssXXX",
            Locale("id", "ID")
        )

        val outputFormat = SimpleDateFormat(
            "HH:mm",
            Locale("id", "ID")
        )

        val date = inputFormat.parse(this)
        outputFormat.format(date!!)
    } catch (e: Exception) {
        ""
    }
}

fun String.toDateOnly(): String {
    // 2026-01-28T14:45:52+07:00 -> 2026-01-28
    return this.substringBefore("T")
}

// 2026-01-28 -> 28 Jan 2026
fun String.formatDateHeader(): String {
    val input = java.time.LocalDate.parse(this)
    val formatter = java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy")
    return input.format(formatter)
}
