package com.example.fastfypconnect.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class FypIdea(
    val id: Int,
    val title: String,
    val domain: String,
    val description: String,
    val supervisor: String,
    val teamSize: Int,
    val filledSlots: Int,
    val skills: List<String>,
    val postedBy: String,
    val status: String = "Open"
) : Parcelable