package com.example.myapplication.screens.register

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.myapplication.Components.SuccessDialog

@Composable
fun RegisterScreen(navController: NavController) {

    val viewModel: RegisterViewModel = viewModel()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var showSuccessDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Create Account ✨",
            style = MaterialTheme.typography.h5
        )

        Spacer(modifier = Modifier.height(20.dp))

        // NAME
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // EMAIL
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // PASSWORD
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        // REGISTER BUTTON
        Button(
            onClick = {
                viewModel.register(name, email, password) {
                    showSuccessDialog = true
                }
            },
            enabled = !viewModel.loading.value,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            if (viewModel.loading.value) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("បង្កើតគណនីថ្មី")
                }
            } else {
                Text("ចុះឈ្មោះចូល")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // GO TO LOGIN BUTTON
        OutlinedButton(
            onClick = {
                navController.navigate("login") {
                    popUpTo("register") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("លោកអ្នកមានគណនីរួចហើយ ចូលគណនី")
        }

        // ERROR MESSAGE
        if (viewModel.errorMessage.value.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = viewModel.errorMessage.value,
                color = MaterialTheme.colors.error
            )
        }
    }

    // SUCCESS DIALOG
    if (showSuccessDialog) {
        SuccessDialog(
            title = "🎉 Success",
            message = "message = \"Account created successfully. Please check your email and verify your account before login.\""
        ) {
            showSuccessDialog = false
            navController.navigate("login") {
                popUpTo("register") { inclusive = true }
            }
        }
    }
}