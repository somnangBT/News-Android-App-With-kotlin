package com.example.myapplication.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    // ប្តូរពី https ទៅ http ដើម្បីជៀសវាងបញ្ហា SSL Certificate
    private const val BASE_URL = "http://api2.isportsapi.com/"

    val api: FootballApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FootballApi::class.java)
    }
}