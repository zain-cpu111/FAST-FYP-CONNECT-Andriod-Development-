package com.example.fastfypconnect.models

import com.google.gson.annotations.SerializedName

// F1: Model for REST API response from HackerNews / public API
data class NewsArticle(
    @SerializedName("objectID")     val id:          String  = "",
    @SerializedName("title")        val title:       String  = "No Title",
    @SerializedName("url")          val url:         String? = null,
    @SerializedName("author")       val author:      String  = "Unknown",
    @SerializedName("points")       val points:      Int     = 0,
    @SerializedName("num_comments") val numComments: Int     = 0,
    @SerializedName("created_at")   val createdAt:   String  = ""
)

// Wrapper for the API list response
data class NewsResponse(
    @SerializedName("hits") val hits: List<NewsArticle> = emptyList()
)