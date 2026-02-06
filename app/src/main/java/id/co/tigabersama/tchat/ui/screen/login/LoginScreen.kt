package id.co.tigabersama.tchat.ui.screen.login

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.co.tigabersama.tchat.R
import id.co.tigabersama.tchat.ui.components.AuthTextField
import id.co.tigabersama.tchat.utils.blueGradient

@Composable
fun LoginScreen(viewModel: LoginViewModel, onNavigateToHome: () -> Unit) {

    val context = LocalContext.current

    val state = viewModel.state.collectAsState()


    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(blueGradient)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Header "Login"
            Spacer(modifier = Modifier.height(80.dp))
            Text(
                text = "Login",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(40.dp))

            // Background(Card Area)
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color.White,
                shape = RoundedCornerShape(topStart = 50.dp, topEnd = 50.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 32.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(40.dp))

                    // Logo & App Name
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Ganti dengan Icon Tactical Chat Anda
                        Image(painter = painterResource(R.drawable.logo), contentDescription = null, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Tactical Chat",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF333333)
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Field Username
                    AuthTextField(
                        label = "Username",
                        placeholder = "Masukkan username Anda",
                        leadingIcon = com.microsoft.fluent.mobile.icons.R.drawable.ic_fluent_person_24_filled,
                        value = username,
                        onValueChange = { username = it }
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Field Password
                    AuthTextField(
                        label = "Password",
                        placeholder = "Masukkan password Anda",
                        leadingIcon = com.microsoft.fluent.mobile.icons.R.drawable.ic_fluent_lock_closed_24_filled,
                        value = password,
                        onValueChange = { password = it },
                        isPassword = true
                    )

                    // Lupa Password
//                    Text(
//                        text = "Lupa Password",
//                        modifier = Modifier
//                            .align(Alignment.End)
//                            .padding(top = 8.dp),
//                        fontSize = 12.sp,
//                        color = Color.Gray
//                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    // Tombol Login
                    Button(
                        onClick = {
                            if (username.isBlank() || password.isBlank()) {
                                Toast.makeText(context, "Username & Password wajib diisi", Toast.LENGTH_SHORT).show()
                                return@Button
                            }
                            viewModel.login(username, password)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        contentPadding = PaddingValues()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(blueGradient),
                            contentAlignment = Alignment.Center
                        ) {
                            if (state.value.isLoading) {
                                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                            }else{
                                Text("Login", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))

                    state.value.error?.let {
                        Text(it, color = Color.Red)
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                    LaunchedEffect(state.value.isLoggedIn) {
                        if (state.value.isLoggedIn) {
                            Toast.makeText(
                                context,
                                "Berhasil Login",
                                Toast.LENGTH_SHORT
                            ).show()

                            onNavigateToHome()
                            viewModel.resetState()
                        }
                    }
                }
            }
        }
    }
}

