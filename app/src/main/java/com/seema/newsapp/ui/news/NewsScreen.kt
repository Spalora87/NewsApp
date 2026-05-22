package com.seema.newsapp.ui.news

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.getValue
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@Composable
fun NewsScreen(viewModel: NewsViewModel = hiltViewModel()) {
    //collectAsStateWithLifecycle automatically stops the network flow when the app goes into the background, saving the user's battery and data.
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    when {
        state.isLoading -> {
            CircularProgressIndicator()
        }

        state.error != null -> {
            Text(text = state.error.toString())
        }

        else -> {

            LazyColumn {
                item {
                    Text("Breaking News", style = MaterialTheme.typography.headlineMedium)
                }
                items(state.breakingNews) { article ->
                    Text(text = article.title)
                }
                item {
                    Text("Trending News", style = MaterialTheme.typography.headlineMedium)
                }
                items(state.trendingNews) { article ->
                    Text(text = article.title)
                }
            }
        }
    }
}