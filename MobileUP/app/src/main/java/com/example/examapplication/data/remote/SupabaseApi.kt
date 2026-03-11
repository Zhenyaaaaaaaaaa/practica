package com.example.examapplication.data.remote

import com.example.examapplication.data.dto.AuthRequest
import com.example.examapplication.data.dto.AuthResponse
import com.example.examapplication.data.dto.AuthUserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query

interface SupabaseApi {

    // POST-запрос для регистрации
    @POST("auth/v1/signup")
    suspend fun signUp(@Body authRequest: AuthRequest): AuthResponse


    // POST-запрос для создания записи в таблице user
    @POST("rest/v1/profiles")
    suspend fun createUser(@Body user: AuthUserDto)


    // DATABASE
    @Headers("Prefer: return=representation")
    @POST("rest/v1/profiles")
    suspend fun insertProfile(
        @Body profile: Map<String, Any>
    ): List<Map<String, Any>>


    @GET("rest/v1/profiles")
    suspend fun getUserByEmail(
        @Query("email") email: String
    ): List<Map<String, Any>>


    @GET("rest/v1/profiles")
    suspend fun getUserByUserId(
        @Query("user_id") userId: String
    ): List<Map<String, Any>>
}