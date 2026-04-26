package com.example.fastfypconnect.models

// Local SQLite model — NOT Parcelable (stored in DB, not passed between screens)
data class FavouriteIdea(
    val favId:      Int    = 0,
    val ideaId:     Int,
    val title:      String,
    val domain:     String,
    val supervisor: String,
    val slots:      String,
    val status:     String,
    val savedAt:    String = ""
)