package com.newsvisuallab.data

import com.newsvisuallab.domain.FeedScenario
import com.newsvisuallab.domain.FeedUiState

fun interface NewsDataSource {
    fun loadFeed(scenario: FeedScenario): FeedUiState
}

interface NewsRepository {
    fun feed(scenario: FeedScenario): FeedUiState
}

class DefaultNewsRepository(
    private val dataSource: NewsDataSource,
) : NewsRepository {
    override fun feed(scenario: FeedScenario): FeedUiState = dataSource.loadFeed(scenario)
}
