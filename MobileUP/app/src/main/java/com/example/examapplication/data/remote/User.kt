package com.example.examapplication.data.remote

data class User(
    val id: String? = null,  // uuid
    val created_at: String? = null,  // timestamptz
    val user_id: String? = null,  // uuid
    val photo: String? = null,  // text
    val firstname: String,  // text
    val lastname: String,  // text
    // Добавим email и password как отдельные поля (если они есть в таблице)
    // или будем использовать user_id для связи с auth
)

// Если email и password хранятся в этой же таблице, то:
data class UserWithAuth(
    val id: String? = null,
    val created_at: String? = null,
    val user_id: String? = null,
    val photo: String? = null,
    val firstname: String,
    val lastname: String,
    val email: String,  // Добавляем если есть
    val password: String  // Добавляем если есть
)