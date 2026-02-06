package id.co.tigabersama.tchat.ui.screen.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.co.tigabersama.tchat.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repository: AuthRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _state.value = LoginState(isLoading = true)

            repository.login(email, password)
                .onSuccess {
                    _state.value = LoginState(data = it)
                    _state.value = LoginState(isLoggedIn = true)
                }
                .onFailure {
                    _state.value = LoginState(error = it.message)
                }
        }
    }

    fun resetState() {
        _state.value = LoginState()
    }
}
