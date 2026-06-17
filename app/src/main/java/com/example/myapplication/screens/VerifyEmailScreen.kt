package com.example.myapplication.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun VerifyEmailScreen(navController: NavController) {

    val auth = FirebaseAuth.getInstance()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("📩 Verify your email")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {

            auth.currentUser?.reload()

            val user = auth.currentUser

            if (user?.isEmailVerified == true) {
                navController.navigate("home") {
                    popUpTo("verify") { inclusive = true }
                }
            }

        }) {
            Text("I have verified")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            auth.currentUser?.sendEmailVerification()
        }) {
            Text("Resend Email")
        }
    }
}