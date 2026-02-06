package id.co.tigabersama.tchat.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.co.tigabersama.tchat.data.remote.response.MessageResponse
import id.co.tigabersama.tchat.utils.toTimeLabel

@Composable
fun ChatMessageItem(
    message: MessageResponse,
    myId: String?
) {
    val isMe = message.sender_id == myId

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
    ) {
        Column(
            horizontalAlignment = if (isMe) Alignment.End else Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .background(
                        color = if (isMe) Color(0xCC2448B1) else Color(0xFFEDEDED),
                        shape = RoundedCornerShape(
                            topStart = 10.dp,
                            topEnd = 10.dp,
                            bottomStart = if (isMe) 10.dp else 0.dp,
                            bottomEnd = if (isMe) 0.dp else 10.dp
                        )
                    )
                    .padding(horizontal = 12.dp, vertical = 4.dp)
                    .widthIn(max = 260.dp)
            ) {
                Column {
                    Text(
                        text = message.content,
                        fontSize = 14.sp,
                        color = if (isMe) Color.White else Color.Black
                    )

                    Text(
                        text = message.timestamp.toTimeLabel(),
                        fontSize = 10.sp,
                        color = if (isMe) Color.White.copy(alpha = 0.7f)
                        else Color.Gray,
                        modifier = Modifier.align(if (isMe) Alignment.End else Alignment.Start)
                    )
                }
            }
        }
    }
}
