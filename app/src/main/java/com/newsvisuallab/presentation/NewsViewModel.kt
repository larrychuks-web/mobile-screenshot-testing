package com.newsvisuallab.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.newsvisuallab.data.DefaultNewsRepository
import com.newsvisuallab.data.FixtureNewsDataSource
import com.newsvisuallab.data.NewsRepository
import com.newsvisuallab.domain.FeedScenario
import com.newsvisuallab.domain.FeedUiState

class NewsViewModel(
    private val repository: NewsRepository =
        DefaultNewsRepository(FixtureNewsDataSource()),
) : ViewModel() {
    var selectedScenario by mutableStateOf(FeedScenario.Populated)
        private set

    var uiState by mutableStateOf<FeedUiState>(repository.feed(FeedScenario.Populated))
        private set

    fun selectScenario(scenario: FeedScenario) {
        selectedScenario = scenario
        uiState = repository.feed(scenario)
    }
}
