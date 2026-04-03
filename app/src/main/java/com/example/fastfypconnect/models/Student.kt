package com.example.fastfypconnect.models

data class Student(
    val name: String,
    val rollNumber: String,
    val department: String,
    val semester: Int,
    val cgpa: Double,
    val email: String,
    val skills: List<String>
)