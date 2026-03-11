package com.example.examapplication.presentation.utils

fun ValidEmail(email: String): Boolean {

    val regex = Regex("^[a-z0-9]+@[a-z0-9]+\\.[a-z]{3,}$")

    return regex.matches(email)
}