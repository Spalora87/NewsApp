package com.seema.newsapp.domain.usecase

import com.seema.newsapp.domain.model.Article
import com.seema.newsapp.domain.model.NetworkResult
import com.seema.newsapp.domain.repository.NewsRepository
import okio.IOException
import javax.inject.Inject

class GetTrendingUsecase @Inject constructor(private val repository: NewsRepository) {

    suspend operator fun  invoke(): NetworkResult<List<Article>>{
        return try {
            val response = repository.getTrendingNews()
            NetworkResult.Success(response)
        }
        catch (e: IOException){
            NetworkResult.Error("Check Internet connection")
        }
        catch (e: Exception){
            NetworkResult.Error("Unexpected Error")
        }
    }
}