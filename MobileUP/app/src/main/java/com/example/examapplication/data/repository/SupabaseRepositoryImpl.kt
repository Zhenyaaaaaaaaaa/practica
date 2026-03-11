package com.example.examapplication.data.repository

import com.example.examapplication.data.dto.AuthRequest
import com.example.examapplication.data.dto.AuthUserDto
import com.example.examapplication.data.mapper.AuthMapper
import com.example.examapplication.data.remote.SupabaseApi
import com.example.examapplication.domain.models.AuthResponseDomain
import com.example.examapplication.domain.models.Rezult
import com.example.examapplication.domain.repository.SupabaseRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseRepositoryImpl @Inject constructor(
    private val api: SupabaseApi
) : SupabaseRepository {

    override suspend fun registerUser(
        email: String,
        password: String
    ): Rezult<AuthResponseDomain> {
        return try {
            // Регистрация
            val response = api.signUp(AuthRequest(email,password))

            val userId = response.user?.id?:throw Exception("stop")

            val authData = AuthMapper.mapToDomain(response)  //AuthResponseDomain

            // создание профиля пользователя
            val userDto = AuthUserDto(
                userId = userId,
                photo = null,
                firstname = null,
                lastname = null,
                address = null,
                phone = null
            )

            // создание записи в таблице user
            api.createUser(userDto)
            Rezult.Success(authData)
        } catch (e: Exception) {
            Rezult.Failure(Exception("Registration failed: ${e.message}"))
        }

    }

    override suspend fun getUserByEmail(email: String): Map<String, Any>? {

        return try {

            val users = api.getUserByEmail(email)

            users.firstOrNull()

        } catch (e: Exception) {

            null

        }
    }

    override suspend fun getUserByUserId(userId: String): Map<String, Any>? {

        return try {

            val users = api.getUserByUserId(userId)

            users.firstOrNull()

        } catch (e: Exception) {

            null

        }
    }
}