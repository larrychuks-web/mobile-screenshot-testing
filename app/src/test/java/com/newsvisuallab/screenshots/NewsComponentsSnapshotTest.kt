package com.newsvisuallab.screenshots

import app.cash.paparazzi.Paparazzi
import app.cash.paparazzi.DeviceConfig
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.newsvisuallab.data.NewsFixtures
import com.newsvisuallab.domain.FeedScenario
import com.newsvisuallab.domain.FeedUiState
import com.newsvisuallab.ui.components.AdvertisementCard
import com.newsvisuallab.ui.components.ArticleTeaserCard
import com.newsvisuallab.ui.components.BreakingBanner
import com.newsvisuallab.ui.components.LiveTickerCard
import com.newsvisuallab.ui.components.NewsFeedScreen
import com.newsvisuallab.ui.components.PremiumTeaserCard
import com.newsvisuallab.ui.components.VideoTeaserCard
import com.newsvisuallab.ui.theme.NewsVisualLabTheme
import org.junit.Rule
import org.junit.Test

class NewsComponentsSnapshotTest {
    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_5.copy(fontScale = 1f, locale = "de-rDE"),
        showSystemUi = false,
    )

    @Test
    fun breakingBannerLight() = paparazzi.snapshot(name = "breaking-banner__light") {
        NewsVisualLabTheme {
            Surface { BreakingBanner(NewsFixtures.breakingNews, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun breakingBannerDark() = paparazzi.snapshot(name = "breaking-banner__dark") {
        NewsVisualLabTheme(darkTheme = true) {
            Surface { BreakingBanner(NewsFixtures.breakingNews, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun liveTicker() = paparazzi.snapshot(name = "live-ticker__two-items") {
        NewsVisualLabTheme {
            Surface { LiveTickerCard(NewsFixtures.liveTicker, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun articleTeaserWithImage() = paparazzi.snapshot(name = "article__with-image") {
        NewsVisualLabTheme {
            Surface { ArticleTeaserCard(NewsFixtures.articleWithImage, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun articleTeaserWithoutImage() = paparazzi.snapshot(name = "article__without-image") {
        NewsVisualLabTheme {
            Surface { ArticleTeaserCard(NewsFixtures.articleWithoutImage, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun longGermanHeadline() = paparazzi.snapshot(name = "article__long-german-headline") {
        NewsVisualLabTheme {
            Surface { ArticleTeaserCard(NewsFixtures.longHeadlineArticle, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun longGermanHeadlineNarrowScreenLargeFont() =
        paparazzi.snapshot(name = "article__long-headline__narrow-large-font") {
            NewsVisualLabTheme {
                val density = LocalDensity.current
                CompositionLocalProvider(
                    LocalDensity provides Density(density.density, fontScale = 1.3f),
                ) {
                    Surface(Modifier.width(320.dp)) {
                        ArticleTeaserCard(
                            NewsFixtures.longHeadlineArticle,
                            Modifier.padding(16.dp),
                        )
                    }
                }
            }
        }

    @Test
    fun videoTeaser() = paparazzi.snapshot(name = "video-teaser__studio-thumbnail") {
        NewsVisualLabTheme {
            Surface { VideoTeaserCard(NewsFixtures.video, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun syntheticAdvertisement() = paparazzi.snapshot(name = "advertisement__synthetic") {
        NewsVisualLabTheme {
            Surface { AdvertisementCard(NewsFixtures.advertisement, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun premiumTeaserDark() = paparazzi.snapshot(name = "premium-teaser__dark") {
        NewsVisualLabTheme(darkTheme = true) {
            Surface { PremiumTeaserCard(NewsFixtures.premium, Modifier.padding(16.dp)) }
        }
    }

    @Test
    fun populatedFeed() = paparazzi.snapshot(name = "feed__populated") {
        NewsVisualLabTheme {
            NewsFeedScreen(
                state = FeedUiState.Populated(NewsFixtures.populatedFeed),
                selectedScenario = FeedScenario.Populated,
                darkTheme = false,
                onScenarioSelected = {},
                onThemeToggle = {},
                modifier = Modifier.fillMaxSize(),
            )
        }
    }

    @Test
    fun loadingFeed() = paparazzi.snapshot(name = "feed__loading") {
        NewsVisualLabTheme {
            NewsFeedScreen(
                state = FeedUiState.Loading,
                selectedScenario = FeedScenario.Loading,
                darkTheme = false,
                onScenarioSelected = {},
                onThemeToggle = {},
                modifier = Modifier.fillMaxSize(),
            )
        }
    }

    @Test
    fun emptyFeed() = paparazzi.snapshot(name = "feed__empty") {
        NewsVisualLabTheme {
            NewsFeedScreen(
                state = FeedUiState.Empty,
                selectedScenario = FeedScenario.Empty,
                darkTheme = false,
                onScenarioSelected = {},
                onThemeToggle = {},
                modifier = Modifier.fillMaxSize(),
            )
        }
    }

    @Test
    fun offlineFeed() = paparazzi.snapshot(name = "feed__offline") {
        NewsVisualLabTheme {
            NewsFeedScreen(
                state = FeedUiState.Offline,
                selectedScenario = FeedScenario.Offline,
                darkTheme = false,
                onScenarioSelected = {},
                onThemeToggle = {},
                modifier = Modifier.fillMaxSize(),
            )
        }
    }

    @Test
    fun errorFeed() = paparazzi.snapshot(name = "feed__error") {
        NewsVisualLabTheme {
            NewsFeedScreen(
                state = FeedUiState.Error("Der Feed konnte gerade nicht geladen werden."),
                selectedScenario = FeedScenario.Error,
                darkTheme = false,
                onScenarioSelected = {},
                onThemeToggle = {},
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
