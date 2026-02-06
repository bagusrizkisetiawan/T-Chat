package id.co.tigabersama.tchat.utils

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Definisi Warna sesuai gambar
fun String.toColor(): Color {
    return Color(android.graphics.Color.parseColor(this))
}

val blueGradient = Brush.linearGradient(
    colors = listOf(
        "#00B4DB".toColor(),
        "#1E58C1".toColor()
    ),
    start = Offset(Float.POSITIVE_INFINITY, 0f),
    end = Offset(0f, 0f)
)
