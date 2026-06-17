package com.example.myapplication.repository

import android.util.Log
import com.example.myapplication.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore



class UserRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    // ---------------------------
    // REGISTER + EMAIL VERIFY
    // ---------------------------
    fun registerUser(
        name: String,
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { authResult ->

                val user = authResult.user

                if (user == null) {
                    onError("User creation failed")
                    return@addOnSuccessListener
                }

                val userId = user.uid

                // STEP 1: Send verification email FIRST
                user.sendEmailVerification()
                    .addOnSuccessListener {

                        // STEP 2: Save user to Firestore
                        val userData = User(
                            id = userId,
                            name = name,
                            email = email
                        )

                        firestore.collection("users")
                            .document(userId)
                            .set(userData)
                            .addOnSuccessListener {
                                onSuccess() // go to verify screen
                            }
                            .addOnFailureListener {
                                onError("Firestore Error: ${it.message}")
                            }

                    }
                    .addOnFailureListener {
                        onError("Email verification failed: ${it.message}")
                    }
            }
            .addOnFailureListener {
                onError("Auth Error: ${it.message}")
            }
    }

    // ---------------------------
    // LOGIN + EMAIL CHECK
    // ---------------------------
    fun loginUser(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {

                val user = auth.currentUser

                if (user == null) {
                    onError("User not found")
                    return@addOnSuccessListener
                }

                if (user.isEmailVerified) {

                    onSuccess() // 👉 GO HOME

                } else {

                    auth.signOut()

                    onError("Email not verified. Please check your inbox.")
                }
            }
            .addOnFailureListener {
                onError("Login failed: ${it.message}")
            }
    }
}
