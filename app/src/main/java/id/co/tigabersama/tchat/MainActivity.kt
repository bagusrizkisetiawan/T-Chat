package id.co.tigabersama.tchat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.co.tigabersama.perisai.data.local.datastore.UserPreference
import id.co.tigabersama.tchat.data.remote.api.ApiConfig
import id.co.tigabersama.tchat.data.remote.response.UserItemResponse
import id.co.tigabersama.tchat.data.repository.AuthRepository
import id.co.tigabersama.tchat.ui.screen.chat.ChatScreen
import id.co.tigabersama.tchat.ui.screen.home.HomeScreen
import id.co.tigabersama.tchat.ui.screen.login.LoginScreen
import id.co.tigabersama.tchat.ui.screen.login.LoginViewModel
import id.co.tigabersama.tchat.ui.screen.splash.SplashScreen
import id.co.tigabersama.tchat.ui.screen.users.UsersScreen
import id.co.tigabersama.tchat.ui.theme.TChatTheme
import id.co.tigabersama.tchat.utils.dataStore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val userPreference = UserPreference(applicationContext.dataStore)

        val apiService = ApiConfig.provideApiService(applicationContext)

        val authRepository = AuthRepository(
            apiService = apiService,
            userPreference = userPreference
        )
        val loginViewModel = LoginViewModel(authRepository)

        setContent {
            TChatTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    App(
                        modifier = Modifier.padding(innerPadding),
                        userPreference = userPreference,
                        loginViewModel = loginViewModel
                    )
                }
            }
        }
    }
}

@Composable
fun App(modifier: Modifier, userPreference: UserPreference, loginViewModel: LoginViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // NavHost mengatur rute navigasi
        NavHost(navController = navController, startDestination = "splash") {

            composable("splash") {
                SplashScreen(navController = navController, userPreference = userPreference)
            }
            composable("login") {
                LoginScreen(
                    loginViewModel,
                    onNavigateToHome = {
                        navController.navigate("home")
                    }
                )
            }

            composable("home") {
                HomeScreen(
                    navController = navController,
                )
            }

            composable("users") {
                UsersScreen(
                    navController = navController,
                )
            }

            composable("chat") {

                val savedStateHandle =
                    navController.previousBackStackEntry?.savedStateHandle

                val roomId = savedStateHandle?.get<String>("roomId")
                val idUser = savedStateHandle?.get<String>("idUser")

                if (idUser != null) {
                    ChatScreen(
                        idUser = idUser,
                        roomId = roomId,
                        userPreference = userPreference,
                        navController = navController
                    )
                }
            }

        }
    }
}


sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Home : Screen("home")
}