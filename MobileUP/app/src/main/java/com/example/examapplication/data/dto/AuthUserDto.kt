package com.example.examapplication.data.dto

import com.google.gson.annotations.SerializedName

data class AuthUserDto(
    @SerializedName("user_id")
    val userId: String,
    val photo: String?,
    val firstname: String?,
    val lastname: String?,
    val address: String?,
    val phone: String?
)
