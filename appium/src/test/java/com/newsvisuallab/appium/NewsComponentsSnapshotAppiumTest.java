package com.newsvisuallab.appium;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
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
    void breakingBannerHeightStaysWithinItsReferenceLayoutBounds() throws Exception {
        WebElement banner = waitForAccessibilityId("breaking-news-banner");
        Rectangle bounds = banner.getRect();
        int maxBannerHeight = (int) (bounds.getWidth() * 0.17);
        int actualBannerHeight = bounds.getHeight();
        captureScreenshot("breaking-banner-regression.png");

        assertTrue(
            actualBannerHeight <= maxBannerHeight,
            "Breaking banner is taller than its reference layout: actual="
                + actualBannerHeight + "px, maximum=" + maxBannerHeight
                + "px for width=" + bounds.getWidth() + "px"
        );
    }

    @Test
    void themeToggleChangesTheRenderedFeedAppearance() throws Exception {
        waitForText("☾  Dunkel").click();
        assertTrue(waitForText("☀  Hell").isDisplayed());
        captureScreenshot("populated-feed-dark.png");
    }
}
