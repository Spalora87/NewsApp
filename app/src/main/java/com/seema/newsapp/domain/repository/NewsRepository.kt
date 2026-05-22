package com.seema.newsapp.domain.repository

import com.seema.newsapp.domain.model.Article

interface NewsRepository {
    suspend fun getTrendingNews(): List<Article>
    suspend fun getBreakingNews(): List<Article>
}