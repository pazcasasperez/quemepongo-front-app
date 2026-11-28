package com.example.quemepongo_front_app.domain.model

data class Category(
    val categoryId: Long,
    val name: String,
    val parentId: Long?
)