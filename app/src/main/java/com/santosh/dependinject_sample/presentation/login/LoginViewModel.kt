package com.santosh.dependinject_sample.presentation.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santosh.dependinject_sample.domain.repository.UserRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val userRepository : UserRepo
) : ViewModel(){
    var username by mutableStateOf("")
    var password by mutableStateOf("")
    var errorMessage by mutableStateOf<String?>(null)
    fun login(onSuccess:(id:String) -> Unit){
        viewModelScope.launch {
            val user = userRepository.getUserByUsername(username)
            if(user==null){
                errorMessage = "user not found"
            }
            else if (user.password != password){
                errorMessage = "Invalid Password"
            }
            else {
                errorMessage = null
                onSuccess(user.username)
            }
        }
    }
}