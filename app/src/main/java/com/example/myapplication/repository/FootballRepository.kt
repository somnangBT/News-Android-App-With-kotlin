package com.example.myapplication.repository

import com.example.myapplication.api.RetrofitInstance

class FootballRepository {

    suspend fun getMatches() =
        RetrofitInstance.api.getLiveScores(
            "Zn4oZb5CAqM5F2id"
        )
}