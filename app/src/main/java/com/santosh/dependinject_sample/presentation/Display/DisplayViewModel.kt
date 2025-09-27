package com.santosh.dependinject_sample.presentation.Display

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santosh.dependinject_sample.domain.model.RandomUser
import com.santosh.dependinject_sample.domain.repository.RandomUserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class DisplayViewModel @Inject constructor(
    private val repository: RandomUserRepository
) : ViewModel() {
     private val _users = MutableStateFlow<List<RandomUser>>(emptyList())
    val users : StateFlow<List<RandomUser>> = _users

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun loadUsers(gender:String?, nationality:String?){
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val result = repository.getRandomUsers(gender,nationality)
                Log.d("DisplayViewModel", "API returned ${result.size} users")
                result.forEach { user ->
                    Log.d("DisplayViewModel", "User: ${user.firstName} ${user.secondName}, Pic: ${user.picUrl}")
                }
                _users.value = result
            } catch (e: Exception) {
                Log.e("DisplayViewModel", "Error fetching users", e)
                _users.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
}