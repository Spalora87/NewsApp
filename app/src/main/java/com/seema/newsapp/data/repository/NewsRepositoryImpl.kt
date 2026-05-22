package com.seema.newsapp.data.repository

import com.seema.newsapp.data.mapper.toDomain
import com.seema.newsapp.data.remote.api.NewsApiService
import com.seema.newsapp.domain.model.Article
import com.seema.newsapp.domain.repository.NewsRepository
import com.seema.newsapp.util.Constants
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(private val newsApiService: NewsApiService) : NewsRepository{
    override suspend fun getBreakingNews(): List<Article> {
        return newsApiService.getBreakingNews()
            .articles
            .map {
                it.toDomain() }

    }

   override suspend fun getTrendingNews(): List<Article> {
       return newsApiService.getTrendingNews()
           .articles
           .map {
               it.toDomain()
           }
   }
}