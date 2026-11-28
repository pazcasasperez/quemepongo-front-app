package com.example.quemepongo_front_app.domain.model

data class Article(
    val articleId: Long,
    val closetId: Long,
    val categoryId: Long,
    val colorId: Long,
    val name: String,
    val size: String?,
    val brand: String?,
    val material: String?,
    val description: String?,
    val imageUrl: String?,
    val active: Boolean,
    val seasonIds: List<Long>
)