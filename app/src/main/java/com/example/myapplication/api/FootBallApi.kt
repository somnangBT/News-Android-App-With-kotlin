package com.example.myapplication.api


import com.example.myapplication.model.LiveScoreResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface FootballApi {

    @GET("sport/football/livescores")
    suspend fun getLiveScores(
        @Query("api_key") apiKey: String
    ): LiveScoreResponse
}