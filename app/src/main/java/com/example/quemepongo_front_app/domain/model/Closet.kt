package com.example.quemepongo_front_app.domain.model

data class Closet(
    val closetId: Long,
    val userId: Long,
    val title: String,
    val description: String?
)