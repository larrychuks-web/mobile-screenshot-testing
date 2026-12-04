package com.newsvisuallab.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.newsvisuallab.domain.FeedUiState
import com.newsvisuallab.ui.components.NewsFeedScreen

@Composable
fun NewsFeedRoute(viewModel: NewsViewModel) {
    var darkTheme by remember { mutableStateOf(false) }
    NewsFeedScreen(
        state = viewModel.uiState,
        selectedScenario = viewModel.selectedScenario,
        darkTheme = darkTheme,
        onScenarioSelected = viewModel::selectScenario,
        onThemeToggle = { darkTheme = !darkTheme },
    )
}
