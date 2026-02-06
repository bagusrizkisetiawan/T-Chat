package id.co.tigabersama.tchat.ui.screen.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.co.tigabersama.tchat.data.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatViewModel(
    private val repository: ChatRepository
) : ViewModel() {
    private val _state = MutableStateFlow(ChatState())
    val state: StateFlow<ChatState> = _state.asStateFlow()

    fun loadChat(chatRoomId: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val messages = repository.getChatRoom(chatRoomId)
                _state.update {
                    it.copy(
                        isLoading = false,
                        roomId = chatRoomId,
                        messages = messages
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }


    fun loadUser(idUser: String) {
        viewModelScope.launch {
            _state.update{it.copy(isLoading = true)}
            try {
                _state.update{it.copy(isLoading = false, userDetailData = repository.getUserDetail(idUser))}
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun sendChat(
        idUserTujuan: String,
        content: String
    ) {
        viewModelScope.launch {
            try {
                val response = repository.sendChat(
                    idUserTujuan = idUserTujuan,
                    content = content
                )

                val roomId = response.data.room_id

                // reload chat setelah kirim
                val messages = repository.getChatRoom(roomId)

                _state.update {
                    it.copy(
                        roomId = roomId,
                        messages = messages
                    )
                }

            } catch (e: Exception) {
                _state.update {
                    it.copy(error = e.message)
                }
            }
        }
    }
}

