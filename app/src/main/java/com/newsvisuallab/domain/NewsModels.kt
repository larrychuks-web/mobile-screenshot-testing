package com.newsvisuallab.domain

data class BreakingNews(
    val headline: String,
    val publishedLabel: String,
)

data class TickerItem(
    val headline: String,
    val timeLabel: String,
)

data class LiveTicker(
    val items: List<TickerItem>,
)

sealed interface FeedItem {
    val id: String
    val headline: String
    val category: String
    val publishedLabel: String
}

data class Article(
    override val id: String,
    override val headline: String,
    override val category: String,
    override val publishedLabel: String,
    val summary: String,
    val illustration: Illustration?,
) : FeedItem

data class VideoStory(
    override val id: String,
    override val headline: String,
    override val category: String,
    override val publishedLabel: String,
    val duration: String,
    val illustration: Illustration,
) : FeedItem

data class Advertisement(
    override val id: String,
    override val headline: String,
    override val category: String = "Anzeige",
    override val publishedLabel: String = "",
    val sponsor: String,
) : FeedItem

data class PremiumStory(
    override val id: String,
    override val headline: String,
    override val category: String,
    override val publishedLabel: String,
    val summary: String,
    val illustration: Illustration?,
) : FeedItem

enum class Illustration {
    CityMorning,
    Parliament,
    Studio,
}

data class FeedContent(
    val breakingNews: BreakingNews?,
    val liveTicker: LiveTicker?,
    val items: List<FeedItem>,
)

enum class FeedScenario(val label: String) {
    Populated("Feed"),
    Loading("Lädt"),
    Empty("Leer"),
    Offline("Offline"),
    Error("Fehler"),
}

sealed interface FeedUiState {
    data object Loading : FeedUiState
    data object Empty : FeedUiState
    data object Offline : FeedUiState
    data class Error(val message: String) : FeedUiState
    data class Populated(val content: FeedContent) : FeedUiState
}
