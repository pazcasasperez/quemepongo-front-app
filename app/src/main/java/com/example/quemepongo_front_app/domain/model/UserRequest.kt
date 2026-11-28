package com.example.quemepongo_front_app.domain.model

data class UserRequest(
    val username: String,
    val password: String,
    val name: String,
    val lastname: String,
    val email: String,
    val birthDate: String?,
    val phone: String?,
    val imageUrl: String?,
    val active: Boolean?
)