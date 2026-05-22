package com.seema.newsapp.di

import com.seema.newsapp.data.remote.api.NewsApiService
import com.seema.newsapp.data.repository.NewsRepositoryImpl
import com.seema.newsapp.domain.repository.NewsRepository
import com.seema.newsapp.domain.usecase.GetNewsUsecase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun getNewsRepository(apiService: NewsApiService): NewsRepository{
        return NewsRepositoryImpl(apiService)
    }
}