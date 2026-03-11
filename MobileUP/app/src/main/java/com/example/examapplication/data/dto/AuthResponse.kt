package com.example.examapplication.data.dto

import com.google.gson.annotations.SerializedName

// ответ от сервера с созданным пользователем
data class AuthResponse(

    val user: SupabaseUser
)

