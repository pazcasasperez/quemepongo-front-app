package com.example.quemepongo_front_app.domain.model

data class User(
    val userId: Long,
    val username: String,
    val name: String,
    val lastname: String,
    val email: String,
    val birthDate: String?,
    val phone: String?,
    val imageUrl: String?,
    val active: Boolean
)