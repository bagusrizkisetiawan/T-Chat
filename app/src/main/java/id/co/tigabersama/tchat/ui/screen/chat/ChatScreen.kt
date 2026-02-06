package id.co.tigabersama.tchat.ui.screen.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import id.co.tigabersama.perisai.data.local.datastore.UserPreference
import id.co.tigabersama.tchat.R
import id.co.tigabersama.tchat.data.remote.response.MessageResponse
import id.co.tigabersama.tchat.data.remote.response.UserDetailData
import id.co.tigabersama.tchat.data.remote.response.UserItemResponse
import id.co.tigabersama.tchat.ui.components.ChatMessageItem
import id.co.tigabersama.tchat.utils.blueGradient
import id.co.tigabersama.tchat.utils.formatDateHeader
import id.co.tigabersama.tchat.utils.toDateOnly
import id.co.tigabersama.tchat.utils.toTimeLabel

@Composable
fun ChatScreen(
    idUser: String?,
    roomId: String?,
    navController: NavController,
    userPreference: UserPreference,
) {
    val context = LocalContext.current

    val viewModel: ChatViewModel = viewModel(
        factory = ChatViewModelFactory(
            context
        )
    )

    LaunchedEffect(idUser) {
        idUser?.let { viewModel.loadUser(it) }
    }
    LaunchedEffect(roomId) {
        roomId?.let { viewModel.loadChat(it) }
    }

    val state by viewModel.state.collectAsState()

    val messages = state.messages
    val userDetailData = state.userDetailData
//    val roomId = state.roomId
    val loading = state.isLoading


    var myId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        myId = userPreference.getMyId().toString()
    }

    var text by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    Box(modifier = Modifier.fillMaxSize()) {

        // 🧱 BACKGROUND CHAT
        Image(
            painter = painterResource(R.drawable.bg_chat), // gambar kamu
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        if (loading){
            Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                CircularProgressIndicator()
            }
        }else{
            Column(modifier = Modifier.fillMaxSize()) {

                userDetailData?.let { ChatHeader(it, navController = navController) }

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    state = listState,
                    contentPadding = PaddingValues(vertical = 8.dp),
                    reverseLayout = true
                ) {
                    itemsIndexed(messages) { index, msg ->

                        val currentDate = msg.timestamp.toDateOnly()
                        val nextDate = messages
                            .getOrNull(index + 1)
                            ?.timestamp
                            ?.toDateOnly()

                        // 🔹 CHAT ITEM DULU
                        ChatMessageItem(
                            message = msg,
                            myId = myId
                        )

                        if (index == messages.lastIndex || currentDate != nextDate) {
                            DateHeader(
                                date = currentDate.formatDateHeader()
                            )
                        }
                    }
                }

                // INPUT CHAT
                ChatInput(
                    text = text,
                    onTextChange = { text = it },
                    onSend = {
                        if (text.isNotBlank()) {
                            viewModel.sendChat(
                                idUserTujuan = idUser.toString(),
                                content = text
                            )
                            text = ""
                        }
                    }
                )
            }
        }
    }
}


@Composable
fun ChatHeader(user: UserDetailData, navController: NavController) {
    Row(
        modifier = Modifier
            .background(Color.White)
            .fillMaxWidth()
            .padding(top = 52.dp, bottom = 12.dp, start = 16.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(
                com.microsoft.fluent.mobile.icons.R.drawable.ic_fluent_arrow_left_24_regular
            ),
            contentDescription = null,
            modifier = Modifier
                .size(20.dp)
                .clickable {
                    navController.popBackStack()
                }

        )
        Spacer(modifier = Modifier.width(12.dp))
        Image(
            painter = painterResource(R.drawable.user),
            contentDescription = null,
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
        )
        Text(
            text = user.name,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 12.dp)
        )
    }
}

@Composable
fun DateHeader(date: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .background(Color(0xFFEFEFEF), RoundedCornerShape(12.dp))
                .padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            Text(date, fontSize = 12.sp, color = Color.Gray)
        }
    }
}


@Composable
fun ChatInput(
    text: String,
    onTextChange: (String) -> Unit,
    onSend: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Transparent)
            .padding(horizontal = 8.dp, vertical = 6.dp)
            .imePadding()
            .navigationBarsPadding(),
        verticalAlignment = Alignment.Bottom
    ) {

        BasicTextField(
            value = text,
            onValueChange =
                onTextChange,
            modifier = Modifier
                .weight(1f)
                .wrapContentHeight()
                .defaultMinSize(minHeight = 48.dp)
                .background(Color(0xFFFFFFFF), RoundedCornerShape(24.dp)),
            textStyle = TextStyle(
                fontSize = 14.sp,
                color = Color.Black,
                platformStyle = PlatformTextStyle(includeFontPadding = false),
                lineHeight = 18.sp
            ),
            maxLines = 3,
            cursorBrush = SolidColor(Color.Black),
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier

                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                        if (text.isEmpty()) {
                            Text(
                                text = "Ketik Chat",
                                style = TextStyle(
                                    color = Color.Gray,
                                    fontSize = 14.sp,
                                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                                )
                            )
                        }
                        innerTextField()
                    }
                }
            }
        )

        Spacer(modifier = Modifier.width(8.dp))

        Button(
            onClick = onSend,
            modifier = Modifier
                .width(48.dp)
                .height(48.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            contentPadding = PaddingValues()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(blueGradient),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(
                        com.microsoft.fluent.mobile.icons.R.drawable.ic_fluent_send_24_filled
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
