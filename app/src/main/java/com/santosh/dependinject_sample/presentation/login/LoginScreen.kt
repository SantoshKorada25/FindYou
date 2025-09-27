package com.santosh.dependinject_sample.presentation.login
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.santosh.dependinject_sample.ui.theme.AppPrimary

@Composable
fun LoginScreen(onNavigateToSignup : () -> Unit , viewModel: LoginViewModel , onLoginSuccess:(String) -> Unit){
    Surface(modifier = Modifier.fillMaxSize().padding(10.dp), color = AppPrimary) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Surface (    shape = RoundedCornerShape(16.dp),
                shadowElevation = 8.dp,
                modifier = Modifier
                    .fillMaxWidth(0.85f) // take 85% of screen width
                    .wrapContentHeight())
            {
                Column(
                    modifier = Modifier
                        .padding(24.dp) // inner padding
                        .wrapContentHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp) // spacing between items
                ) {
                    Text("Login", fontSize = 24.sp, color = Color.Black)
                    TextField(
                        value = viewModel.username,
                        onValueChange = {viewModel.username = it},
                        label = { Text("Username") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    TextField(
                        value = viewModel.password,
                        onValueChange = {viewModel.password = it},
                        label = { Text("Password") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = { viewModel.login (onSuccess = onLoginSuccess)},
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Login")
                    }
                    viewModel.errorMessage ?. let {
                        Text(it, color = Color.Red , modifier = Modifier.padding(top = 8.dp), fontSize = 18.sp)
                    }
                    Text("Didn't have account ? " , style = MaterialTheme.typography.bodySmall)
                    Button(
                        onClick = { onNavigateToSignup() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Sign up")
                    }
                }
            }
        }
        }
}