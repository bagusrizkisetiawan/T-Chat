package id.co.tigabersama.tchat.ui.screen.users

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import id.co.tigabersama.tchat.data.remote.api.ApiConfig
import id.co.tigabersama.tchat.data.repository.UserRepository

class UsersViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val api = ApiConfig.provideApiService(context)
        val repo = UserRepository(api)
        return UsersViewModel(repo) as T
    }
}
