package com.example.myapplication.screens.register

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.repository.UserRepository

class RegisterViewModel : ViewModel() {

    private val repository = UserRepository()

    var loading = mutableStateOf(false)
    var errorMessage = mutableStateOf("")

    fun register(
        name: String,
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        loading.value = true

        repository.registerUser(
            name,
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