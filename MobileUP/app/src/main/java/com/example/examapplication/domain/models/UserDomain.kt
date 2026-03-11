package com.example.examapplication.domain.models

data class UserDomain(

    val userId: String,
    val photo: String?,
    val firstname: String?,
    val lastname: String?,
    val address: String?,
    val phone: String?
)