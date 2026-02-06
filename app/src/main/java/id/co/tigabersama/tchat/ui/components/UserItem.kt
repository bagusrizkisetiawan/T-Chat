package id.co.tigabersama.tchat.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.co.tigabersama.tchat.data.remote.response.UserItemResponse

@Composable
fun UserItem(
    user: UserItemResponse,
    onClick: (UserItemResponse) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(user) }
            .padding(12.dp)
    ) {
        Text(text = user.name, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Text(text = "@${user.username}", fontSize = 12.sp, color = Color.Gray)
    }
}
