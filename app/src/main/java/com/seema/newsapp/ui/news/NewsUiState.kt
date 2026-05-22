package com.seema.newsapp.ui.news

import com.seema.newsapp.domain.model.Article

data class NewsUiState( val isLoading: Boolean = false,
                        val trendingNews: List<Article> = emptyList(),
                        val breakingNews:List<Article> = emptyList(),
                        val error: String? = null)
