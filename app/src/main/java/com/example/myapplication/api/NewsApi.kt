package com.example.myapplication.api

import com.example.myapplication.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("v2/top-headlines")
    suspend fun getSportsNews(
        @Query("category") category: String = "sports",
        @Query("language") language: String = "en",
        @Query("apiKey") apiKey: String = "YOUR_NEWS_API_KEY" // សូមយក API Key ពី newsapi.org
    ): NewsResponse
}
