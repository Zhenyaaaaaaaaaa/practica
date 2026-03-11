package com.example.examapplication.data.mapper

import com.example.examapplication.data.dto.AuthResponse
import com.example.examapplication.data.dto.SupabaseUser
import com.example.examapplication.domain.models.AuthResponseDomain
import com.example.examapplication.domain.models.UserDomain

object AuthMapper {
    fun mapToDomain(response: AuthResponse): AuthResponseDomain {
        return AuthResponseDomain(

            user = mapToDomain(response.user)
        )
    }

    // преобразование dto.AuthUserDto в domain.AuthUserDomain
    fun mapToDomain(dto: SupabaseUser): UserDomain {
        return UserDomain(
            userId = dto.id,
            photo =null,
            firstname =null,
            lastname =null,
            address =null,
            phone =null
        )
    }

}
