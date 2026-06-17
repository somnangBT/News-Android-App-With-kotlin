package com.example.myapplication.screens.Login

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.repository.UserRepository



fun register(
    name: String,
    email: String,
    password: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    // Logic for Firebase Auth...
}

class LoginViewModel : ViewModel() {

    private val repository = UserRepository()

    var loading = mutableStateOf(false)
    var errorMessage = mutableStateOf("")

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        loading.value = true

        repository.loginUser(
            email,
            password,
            onSuccess = {
                loading.value = false
                onSuccess()

            },
            onError = {
                loading.value = false
                errorMessage.value = it
            }
        )
    }
}
