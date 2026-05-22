package com.seema.newsapp.ui.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.seema.newsapp.domain.model.NetworkResult
import com.seema.newsapp.domain.usecase.GetNewsUsecase
import com.seema.newsapp.domain.usecase.GetTrendingUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * owns state,
 * modifies state,
 * exposes immutable state
 */
@HiltViewModel
class NewsViewModel @Inject constructor(private val getNewsUsecase: GetNewsUsecase,private val getTrendingUsecase:GetTrendingUsecase) : ViewModel() {
    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch { fetchBreakingNews() }
        viewModelScope.launch { fetchTrendingNews() }
    }

    suspend fun fetchBreakingNews() {
        // .update{it.copy..)} will ensures thread safety and preserves existing state.

       // _uiState.update { it.copy(isLoading = true, error = null) }
        val news = getNewsUsecase()
        when (news) {
            is NetworkResult.Success -> {
                _uiState.update {
                    it.copy(
                        breakingNews = news.data
                    )
                }

            }

            is NetworkResult.Error -> {
                _uiState.update {
                    it.copy(
                        error = news.message
                    )
                }
            }

            is NetworkResult.Loading -> {
                _uiState.update {
                    it.copy(
                        isLoading = true
                    )
                }
            }

        }


    }

    suspend fun fetchTrendingNews() {
        // .update{it.copy..)} will ensures thread safety and preserves existing state.
    val news = getTrendingUsecase()
        when (news) {
            is NetworkResult.Success -> {
                _uiState.update {
                    it.copy(
                        trendingNews = news.data
                    )
                }

            }

            is NetworkResult.Error -> {
                _uiState.update {
                    it.copy(
                        error = news.message
                    )
                }
            }

            is NetworkResult.Loading -> {
                _uiState.update {
                    it.copy(
                        isLoading = true
                    )
                }
            }


        }
    }
}
