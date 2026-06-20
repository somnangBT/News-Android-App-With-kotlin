package com.example.myapplication.repository

import com.example.myapplication.api.RetrofitInstance

class NewsRepository {
    suspend fun getNews() = RetrofitInstance.newsApi.getSportsNews()
}
