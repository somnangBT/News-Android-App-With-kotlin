package com.example.myapplication.Components


import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable

@Composable
fun SuccessDialog(
    title: String,
    message: String,
    onConfirm: () -> Unit
) {

    AlertDialog(
        onDismissRequest = {},

        title = {
            Text(title)
        },

        text = {
            Text(message)
        },

        confirmButton = {
            Button(
                onClick = onConfirm
            ) {
                Text("OK")
            }
        }
    )
}