package com.newsvisuallab.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.newsvisuallab.domain.FeedScenario
import com.newsvisuallab.domain.FeedUiState

@Composable
fun NewsFeedScreen(
    state: FeedUiState,
    selectedScenario: FeedScenario,
    darkTheme: Boolean,
    onScenarioSelected: (FeedScenario) -> Unit,
    onThemeToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Masthead(darkTheme = darkTheme, onThemeToggle = onThemeToggle)
        ScenarioSelector(
            selectedScenario = selectedScenario,
            onScenarioSelected = onScenarioSelected,
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
        when (state) {
            FeedUiState.Loading -> LoadingFeedState(Modifier.weight(1f))
            FeedUiState.Empty -> EmptyFeedState(Modifier.weight(1f))
            FeedUiState.Offline -> OfflineFeedState(
                modifier = Modifier.weight(1f),
                onRetry = { onScenarioSelected(FeedScenario.Populated) },
            )
            is FeedUiState.Error -> ErrorFeedState(
                message = state.message,
                modifier = Modifier.weight(1f),
                onRetry = { onScenarioSelected(FeedScenario.Populated) },
            )
            is FeedUiState.Populated -> PopulatedFeed(state, Modifier.weight(1f))
        }
    }
}

@Composable
private fun Masthead(darkTheme: Boolean, onThemeToggle: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 18.dp, end = 10.dp, top = 14.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                "MORGEN",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 24.sp,
                lineHeight = 27.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = -0.5.sp,
            )
            Text(
                "NACHRICHTEN · GUT EINGEORDNET",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 8.sp,
                letterSpacing = 0.9.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }
        TextButton(onClick = onThemeToggle) {
            Text(
                text = if (darkTheme) "☀  Hell" else "☾  Dunkel",
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 12.sp,
            )
        }
    }
}

@Composable
private fun ScenarioSelector(
    selectedScenario: FeedScenario,
    onScenarioSelected: (FeedScenario) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        FeedScenario.entries.forEach { scenario ->
            FilterChip(
                selected = scenario == selectedScenario,
                onClick = { onScenarioSelected(scenario) },
                label = { Text(scenario.label, fontSize = 12.sp) },
            )
        }
    }
}

@Composable
private fun PopulatedFeed(
    state: FeedUiState.Populated,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        state.content.breakingNews?.let { breaking ->
            item(key = "breaking") { BreakingBanner(breaking) }
        }
        state.content.liveTicker?.let { ticker ->
            item(key = "live-ticker") { LiveTickerCard(ticker) }
        }
        item(key = "section-heading") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 1.dp, bottom = 1.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    "DAS WICHTIGSTE",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.2.sp,
                )
                Spacer(Modifier.weight(1f))
                Text("ALLE THEMEN  →", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp)
            }
        }
        items(state.content.items, key = { it.id }) { item ->
            FeedItemCard(item)
        }
        item(key = "feed-footer") {
            Text(
                "Das war der Überblick für heute.",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 22.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 12.sp,
            )
        }
    }
}
