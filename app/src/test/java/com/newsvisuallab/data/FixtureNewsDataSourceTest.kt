package com.newsvisuallab.data

import com.newsvisuallab.domain.FeedScenario
import com.newsvisuallab.domain.FeedUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FixtureNewsDataSourceTest {
    private val source = FixtureNewsDataSource()

    @Test
    fun populatedFixtureContainsEveryReusableFeedItemType() {
        val state = source.loadFeed(FeedScenario.Populated)

        assertTrue(state is FeedUiState.Populated)
        val content = (state as FeedUiState.Populated).content
        assertEquals(2, content.liveTicker?.items?.size)
        assertEquals(
            setOf("Article", "VideoStory", "Advertisement", "PremiumStory"),
            content.items.map { it::class.simpleName }.toSet(),
        )
        assertEquals(3, content.items.filterIsInstance<com.newsvisuallab.domain.Article>().size)
    }

    @Test
    fun fixtureResultsAreStableAndUseFixedEditorialLabels() {
        val first = source.loadFeed(FeedScenario.Populated)
        val second = source.loadFeed(FeedScenario.Populated)

        assertEquals(first, second)
        val content = (first as FeedUiState.Populated).content
        assertEquals("Vor 4 Minuten", content.breakingNews?.publishedLabel)
        assertEquals("Heute, 10:18", content.items.first().publishedLabel)
    }

    @Test
    fun eachFeedScenarioMapsToAnExplicitUiState() {
        assertTrue(source.loadFeed(FeedScenario.Loading) is FeedUiState.Loading)
        assertTrue(source.loadFeed(FeedScenario.Empty) is FeedUiState.Empty)
        assertTrue(source.loadFeed(FeedScenario.Offline) is FeedUiState.Offline)
        assertEquals(
            "Der Feed konnte gerade nicht geladen werden.",
            (source.loadFeed(FeedScenario.Error) as FeedUiState.Error).message,
        )
    }

    @Test
    fun repositoryDelegatesScenarioSelectionToItsInjectedDataSource() {
        var requestedScenario: FeedScenario? = null
        val expected = FeedUiState.Offline
        val repository = DefaultNewsRepository(
            dataSource = NewsDataSource { scenario ->
                requestedScenario = scenario
                expected
            },
        )

        assertEquals(expected, repository.feed(FeedScenario.Offline))
        assertEquals(FeedScenario.Offline, requestedScenario)
    }
}
