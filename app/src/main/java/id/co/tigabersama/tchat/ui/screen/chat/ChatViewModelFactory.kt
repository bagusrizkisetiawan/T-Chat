package id.co.tigabersama.tchat.ui.screen.chat

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import id.co.tigabersama.tchat.data.remote.api.ApiConfig
import id.co.tigabersama.tchat.data.repository.ChatRepository
import id.co.tigabersama.tchat.data.repository.UserRepository
import id.co.tigabersama.tchat.ui.screen.users.UsersViewModel

class ChatViewModelFactory(
    private val context: Context,
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val api = ApiConfig.provideApiService(context)
        val repo = ChatRepository(api)
        return ChatViewModel(repo) as T
    }
}
