package com.newsvisuallab.appium;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NewsComponentsSnapshotAppiumTest extends BrowserStackAppTest {
    @Test
    void breakingNewsAndLiveTickerRenderOnDevice() throws Exception {
        assertTrue(waitForText("EILMELDUNG").isDisplayed());
        assertTrue(waitForText("Bundestag einigt sich auf neues Zukunftspaket").isDisplayed());
        assertTrue(waitForText("Liveticker").isDisplayed());
        assertTrue(waitForText("Koalition stellt Eckpunkte in Berlin vor").isDisplayed());
        assertScreenMatchesGolden(
            "com.newsvisuallab.screenshots_NewsComponentsSnapshotTest_populatedFeed_feed__populated.png",
            "breaking-banner-and-live-ticker.png"
        );
    }

    @Test
    void themeToggleChangesTheRenderedFeedAppearance() throws Exception {
        waitForTextContaining("Dunkel").click();
        assertTrue(waitForTextContaining("Hell").isDisplayed());
        assertTrue(scrollToText("Die stille Revolution auf Deutschlands Schienen").isDisplayed());
        assertTrue(scrollToText("MORGEN+").isDisplayed());
        captureScreenshot("populated-feed-dark.png");
    }

    @Test
    void longGermanHeadlineRendersInTheFeed() throws Exception {
        assertScreenMatchesGolden(
            "com.newsvisuallab.screenshots_NewsComponentsSnapshotTest_populatedFeed_feed__populated.png",
            "long-german-headline-feed.png"
        );
        assertTrue(scrollToText(
            "Bundestag beschliesst umfassendes Zukunftspaket: Was sich für Familien, "
                + "Unternehmen und den Alltag in Deutschland jetzt ändert"
        ).isDisplayed());
    }
}
