package com.seema.newsapp.data.remote.dto

//DTO are for API response model, never expose DTO directly to UI
data class ArticleDto(
    val title: String?,
    val description: String?,
    val urlToImage: String?
)
