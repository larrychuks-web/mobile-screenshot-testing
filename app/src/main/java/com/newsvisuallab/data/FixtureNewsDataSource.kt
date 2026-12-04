package com.newsvisuallab.data

import com.newsvisuallab.domain.Advertisement
import com.newsvisuallab.domain.Article
import com.newsvisuallab.domain.BreakingNews
import com.newsvisuallab.domain.FeedContent
import com.newsvisuallab.domain.FeedItem
import com.newsvisuallab.domain.FeedScenario
import com.newsvisuallab.domain.FeedUiState
import com.newsvisuallab.domain.Illustration
import com.newsvisuallab.domain.LiveTicker
import com.newsvisuallab.domain.PremiumStory
import com.newsvisuallab.domain.TickerItem
import com.newsvisuallab.domain.VideoStory

object NewsFixtures {
    const val LONG_HEADLINE =
        "Bundestag beschliesst umfassendes Zukunftspaket: Was sich für Familien, " +
            "Unternehmen und den Alltag in Deutschland jetzt ändert"

    val breakingNews = BreakingNews(
        headline = "Bundestag einigt sich auf neues Zukunftspaket",
        publishedLabel = "Vor 4 Minuten",
    )

    val liveTicker = LiveTicker(
        items = listOf(
            TickerItem("Koalition stellt Eckpunkte in Berlin vor", "10:42"),
            TickerItem("Reaktionen aus den Ländern erwartet", "10:36"),
        ),
    )

    val articleWithImage = Article(
        id = "article-city-morning-01",
        category = "INLAND",
        headline = "Ein neuer Morgen für die Innenstadt",
        summary = "Wie Städte ihre Zentren lebenswerter und grüner gestalten.",
        publishedLabel = "Heute, 10:18",
        illustration = Illustration.CityMorning,
    )

    val articleWithoutImage = Article(
        id = "article-policy-brief-02",
        category = "POLITIK",
        headline = "Die wichtigsten Beschlüsse im Überblick",
        summary = "Die Einigung bringt Veränderungen für Bürgerinnen und Bürger.",
        publishedLabel = "Heute, 09:54",
        illustration = null,
    )

    val video = VideoStory(
        id = "video-city-report-03",
        category = "VIDEO",
        headline = "Vor Ort: So verändert sich das Quartier",
        publishedLabel = "Heute, 09:31",
        duration = "03:24",
        illustration = Illustration.Studio,
    )

    val advertisement = Advertisement(
        id = "ad-solar-04",
        headline = "Mehr Energie für morgen",
        sponsor = "Nordlicht Energie · Synthetische Anzeige",
    )

    val premium = PremiumStory(
        id = "premium-economy-05",
        category = "WIRTSCHAFT",
        headline = "Die stille Revolution auf Deutschlands Schienen",
        summary = "Einblicke und Analysen für unsere Morgen-Leser.",
        publishedLabel = "Heute, 08:55",
        illustration = Illustration.Parliament,
    )

    val longHeadlineArticle = Article(
        id = "article-long-headline-06",
        category = "HINTERGRUND",
        headline = LONG_HEADLINE,
        summary = "Die wichtigsten Punkte und was sie konkret bedeuten.",
        publishedLabel = "Heute, 08:20",
        illustration = null,
    )

    val populatedFeed = FeedContent(
        breakingNews = breakingNews,
        liveTicker = liveTicker,
        items = listOf(
            articleWithImage,
            articleWithoutImage,
            video,
            advertisement,
            premium,
            longHeadlineArticle,
        ),
    )
}

class FixtureNewsDataSource : NewsDataSource {
    override fun loadFeed(scenario: FeedScenario): FeedUiState = when (scenario) {
        FeedScenario.Populated -> FeedUiState.Populated(NewsFixtures.populatedFeed)
        FeedScenario.Loading -> FeedUiState.Loading
        FeedScenario.Empty -> FeedUiState.Empty
        FeedScenario.Offline -> FeedUiState.Offline
        FeedScenario.Error -> FeedUiState.Error(
            message = "Der Feed konnte gerade nicht geladen werden.",
        )
    }

    fun itemFixtures(): List<FeedItem> = listOf(
        NewsFixtures.articleWithImage,
        NewsFixtures.articleWithoutImage,
        NewsFixtures.video,
        NewsFixtures.advertisement,
        NewsFixtures.premium,
        NewsFixtures.longHeadlineArticle,
    )
}
