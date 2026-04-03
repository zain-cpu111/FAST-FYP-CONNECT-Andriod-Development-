package com.example.fastfypconnect.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Proposal(
    val id: String,
    val title: String,
    val supervisor: String,
    val status: String,
    val submittedDate: String,
    val description: String
) : Parcelable