package com.newsvisuallab.appium;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NewsComponentsSnapshotAppiumTest extends BrowserStackAppTest {
    @Test
    void breakingNewsAndLiveTickerRenderOnDevice() throws Exception {
        assertTrue(waitForText("EILMELDUNG").isDisplayed());
        assertTrue(waitForText("Bundestag einigt sich auf neues Zukunftspaket").isDisplayed());
        assertTrue(waitForText("Liveticker").isDisplayed());
        captureScreenshot("breaking-banner-and-live-ticker.png");
    }

    @Test
    void themeToggleChangesTheRenderedFeedAppearance() throws Exception {
        waitForText("☾  Dunkel").click();
        assertTrue(waitForText("☀  Hell").isDisplayed());
        captureScreenshot("populated-feed-dark.png");
    }
}
