package com.example.fastfypconnect.api

import com.example.fastfypconnect.models.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

// F1: Retrofit interface — fetches tech/programming news from HackerNews API
// Free public API, no key required
interface ApiService {

    @GET("search")
    suspend fun getTechNews(
        @Query("query")        query:    String = "android programming",
        @Query("tags")         tags:     String = "story",
        @Query("hitsPerPage")  pageSize: Int    = 20
    ): NewsResponse
}