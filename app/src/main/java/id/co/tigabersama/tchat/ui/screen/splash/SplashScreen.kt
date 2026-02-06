package id.co.tigabersama.tchat.ui.screen.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import id.co.tigabersama.perisai.data.local.datastore.UserPreference
import id.co.tigabersama.tchat.R
import id.co.tigabersama.tchat.Screen

@Composable
fun SplashScreen(
    navController: NavHostController,
    userPreference: UserPreference
) {
    LaunchedEffect(Unit) {
        val token = userPreference.getAccessToken()

        if (token.isNullOrEmpty()) {
            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        } else {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        }
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(R.drawable.logo), contentDescription = null, modifier = Modifier.size(68.dp))
    }
}