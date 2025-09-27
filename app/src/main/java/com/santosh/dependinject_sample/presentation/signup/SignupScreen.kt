package com.santosh.dependinject_sample.presentation.signup
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.santosh.dependinject_sample.ui.theme.AppPrimary

@Composable
fun SignupScreen(onSignupSuccess:()-> Unit, viewModel: SignupViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    Surface  (modifier = Modifier
        .fillMaxSize()
        .padding(10.dp), color = AppPrimary){
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .wrapContentHeight()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("Sign Up", fontSize = 24.sp, color = Color.Black)
                    TextField(
                        value = uiState.username,
                        onValueChange = { viewModel.onUsernameChanged(it) },
                        label = { Text("Username") },
                        modifier = Modifier.fillMaxWidth(),
                        isError = uiState.usernameError != null
                    )
                    uiState.usernameError?.let {
                        Text(text = it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.align(Alignment.Start))
                    }
                    TextField(
                        value = uiState.email,
                        onValueChange = { viewModel.onEmailChanged(it) },
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        isError = uiState.emailError != null
                    )
                    uiState.emailError?.let {
                        Text(text = it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.align(Alignment.Start))
                    }
                    TextField(
                        value = uiState.password,
                        onValueChange = { viewModel.onPasswordChanged(it) },
                        label = { Text("Password") },
                        modifier = Modifier.fillMaxWidth(),
                        isError = uiState.passwordError != null
                    )
                    uiState.passwordError?.let {
                        Text(text = it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.align(Alignment.Start))
                    }
                    Button(onClick = { viewModel.register { onSignupSuccess() }},
                        modifier = Modifier.fillMaxWidth())
                    {
                        Text("Register")
                    }
                }
            }
        }
    }
}