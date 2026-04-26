package com.example.fastfypconnect.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// F1: Singleton Retrofit instance pointing to HackerNews API
object RetrofitClient {

    // HackerNews Algolia API — free, no API key needed
    private const val BASE_URL = "https://hn.algolia.com/api/v1/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}