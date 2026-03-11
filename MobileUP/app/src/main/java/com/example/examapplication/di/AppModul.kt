package com.example.examapplication.di

import com.example.examapplication.data.remote.SupabaseApi
import com.example.examapplication.data.repository.SupabaseRepositoryImpl
import com.example.examapplication.domain.repository.SupabaseRepository
import com.example.examapplication.domain.usecase.SignUpUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModul {

    @Provides
    @Singleton
    fun ProvidesRepository(api: SupabaseApi): SupabaseRepository{
        return SupabaseRepositoryImpl(api)
    }

    @Provides
    @Singleton
    fun ProvidesSignUpUseCase(supabaseRepository: SupabaseRepository): SignUpUseCase{
        return SignUpUseCase(supabaseRepository)
    }
}