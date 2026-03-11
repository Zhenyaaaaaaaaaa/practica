package com.example.examapplication.domain.repository

import com.example.examapplication.data.dto.AuthResponse
import com.example.examapplication.domain.models.AuthResponseDomain
import com.example.examapplication.domain.models.Rezult

interface SupabaseRepository {
    suspend fun registerUser(
        email: String,
        password: String
    ): Rezult<AuthResponseDomain>


    suspend fun getUserByEmail(email: String): Map<String, Any>?
    suspend fun getUserByUserId(userId: String): Map<String, Any>?
}