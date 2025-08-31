package com.example.penalumni.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.penalumni.data.User
import com.example.penalumni.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {

    fun registerUser(user: User) {
        viewModelScope.launch {
            repository.registerUser(user)
        }
    }

    fun loginUser(studentNumber: String, password: String, onResult: (User?) -> Unit) {
        viewModelScope.launch {
            val user = repository.loginUser(studentNumber, password)
            onResult(user)
        }
    }
}
