package com.seema.newsapp.presentation.viewmodel

import androidx.compose.ui.semantics.error
import app.cash.turbine.test
import com.seema.newsapp.domain.model.Article
import com.seema.newsapp.domain.model.NetworkResult
import com.seema.newsapp.domain.usecase.GetNewsUsecase
import com.seema.newsapp.domain.usecase.GetTrendingUsecase
import com.seema.newsapp.ui.news.NewsViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NewsViewModelTest {

    private val getBreakingNewsUseCase: GetNewsUsecase = mockk()
    private val getTrendingNewsUseCase: GetTrendingUsecase = mockk()
    private lateinit var viewModel: NewsViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchNews updates uiState with success for both breaking and trending news`() = runTest {
        // Given (Mock data)
        val breakingArticles = listOf(Article(title = "Breaking", description = "Desc", url = "", urlToImage = ""))
        val trendingArticles = listOf(Article(title = "Trending", description = "Desc", url = "", urlToImage = ""))

        coEvery { getBreakingNewsUseCase() } returns NetworkResult.Success(breakingArticles)
        coEvery { getTrendingNewsUseCase() } returns NetworkResult.Success(trendingArticles)

        // When
        viewModel = NewsViewModel(getBreakingNewsUseCase, getTrendingNewsUseCase)

        // Then (Observe using Turbine)
        viewModel.uiState.test {
            // 1. Initial State
            val initialState = awaitItem()
            assertEquals(true, initialState.isLoading)

            // 2. Success State (Wait for coroutines to finish)
            val successState = awaitItem()
            assertEquals(false, successState.isLoading)
            assertEquals(breakingArticles, successState.breakingNews)
            assertEquals(trendingArticles, successState.trendingNews)
            assertEquals(null, successState.error)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `fetchNews updates uiState with error when usecase fails`() = runTest {
        // Given
        val errorMessage = "Network Error"
        coEvery { getBreakingNewsUseCase() } returns NetworkResult.Error(errorMessage)
        coEvery { getTrendingNewsUseCase() } returns NetworkResult.Success(emptyList())

        // When
        viewModel = NewsViewModel(getBreakingNewsUseCase, getTrendingNewsUseCase)

        // Then
        viewModel.uiState.test {
            awaitItem() // Skip loading
            val errorState = awaitItem()

            assertEquals(false, errorState.isLoading)
            assertEquals(errorMessage, errorState.error)

            cancelAndIgnoreRemainingEvents()
        }
    }
}