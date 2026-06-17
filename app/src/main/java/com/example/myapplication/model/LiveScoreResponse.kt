package com.example.myapplication.model

import com.google.gson.annotations.SerializedName

data class LiveScoreResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String?,
    @SerializedName("data")
    val data: List<Match>? // ប្តូរជា Nullable ដើម្បីការពារ Error ពេលគ្មានទិន្នន័យ
)