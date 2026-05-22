package com.seema.newsapp.data.remote.api

import com.seema.newsapp.data.remote.dto.NewsResponseDto
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query


interface NewsApiService {

    @GET("v2/top-headlines")
    suspend fun getBreakingNews(
        @Query("category") category: String = "general",

    ): NewsResponseDto


    @GET("v2/top-headlines")
    suspend fun getTrendingNews(
        @Query("category") category: String = "business" ,// Simulating trending

    ): NewsResponseDto
}