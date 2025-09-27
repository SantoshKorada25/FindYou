package com.santosh.dependinject_sample.presentation.signup
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santosh.dependinject_sample.domain.model.User
import com.santosh.dependinject_sample.domain.repository.UserRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class   SignupViewModel @Inject constructor(
    private val userRepository: UserRepo
) : ViewModel(){

    private val _uiState = MutableStateFlow(SignupUiState())
    val uiState: StateFlow<SignupUiState> = _uiState

    fun onUsernameChanged(value:String) {
        _uiState.value = _uiState.value.copy(
            username = value,
            usernameError = if (value.isBlank()) "Please fill username" else null
        )
    }
    fun onEmailChanged(value:String) {
        _uiState.value = _uiState.value.copy(email = value, emailError = if(value.isBlank()) "Please fill in email" else null
        )
    }
    fun onPasswordChanged(value:String){
        _uiState.value = _uiState.value.copy(
            password = value,
            passwordError = if (value.isBlank()) "Please fill in password" else null
        )
    }
    fun register(onSuccess:() -> Unit) {
        val current = _uiState.value
        var hasError = false
        val usernameError = if(current.username.isBlank()) "Please fill in username" else null
        val emailError = if(current.email.isBlank()) "Please fill the email" else null
        val passwordError = if(current.password.isBlank()) "Please fill the password" else null
        if(usernameError != null || emailError != null || passwordError != null){
            _uiState.value = current.copy(
                usernameError = usernameError,
                emailError = emailError,
                passwordError = passwordError
            )
            hasError = true
        }
        if(!hasError){
            viewModelScope.launch {
                userRepository.register(
                    User(username = current.username , email = current.email , password = current.password  )
                )
                onSuccess()
            }
        }
    }
}