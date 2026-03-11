package com.example.examapplication.domain.usecase

import com.example.examapplication.domain.models.AuthResponseDomain
import com.example.examapplication.domain.models.Rezult
import com.example.examapplication.domain.repository.SupabaseRepository
import javax.inject.Inject

class SignUpUseCase @Inject constructor(
    private val userRepository: SupabaseRepository
) {
    suspend operator fun invoke(
        email: String,
        password: String
    ): Rezult<AuthResponseDomain> {
        return userRepository.registerUser(email,password)
    }
}
