package com.newsvisuallab.appium;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FixtureNewsDataSourceAppiumTest extends BrowserStackAppTest {
    private static final String GOLDEN_PREFIX =
        "com.newsvisuallab.screenshots_NewsComponentsSnapshotTest_";

    @Test
    void populatedFixtureDisplaysStableNewsContentAcrossFeedItemTypes() throws Exception {
        waitForText("EILMELDUNG");
        waitForText("Bundestag einigt sich auf neues Zukunftspaket");
        waitForText("Liveticker");
        waitForText("Koalition stellt Eckpunkte in Berlin vor");
        waitForText("Reaktionen aus den Ländern erwartet");
        assertScreenMatchesGolden(
            GOLDEN_PREFIX + "populatedFeed_feed__populated.png",
            "feed-populated-golden-comparison.png"
        );

        assertTrue(scrollToText("Ein neuer Morgen für die Innenstadt").isDisplayed());
        assertTrue(waitForText("INLAND").isDisplayed());
        assertTrue(waitForTextContaining("Heute, 10:18").isDisplayed());
        assertTrue(scrollToText("Die wichtigsten Beschlüsse im Überblick").isDisplayed());
        assertTrue(waitForText("POLITIK").isDisplayed());
        assertTrue(scrollToText("Vor Ort: So verändert sich das Quartier").isDisplayed());
        assertTrue(waitForText("VIDEO").isDisplayed());
        assertTrue(scrollToText("Mehr Energie für morgen").isDisplayed());
        assertTrue(waitForText("Nordlicht Energie · Synthetische Anzeige").isDisplayed());
        assertTrue(scrollToText("Die stille Revolution auf Deutschlands Schienen").isDisplayed());
        assertTrue(scrollToText("MORGEN+").isDisplayed());
        assertTrue(scrollToText(
            "Bundestag beschliesst umfassendes Zukunftspaket: Was sich für Familien, "
                + "Unternehmen und den Alltag in Deutschland jetzt ändert"
        ).isDisplayed());
    }

    @Test
    void scenarioSelectorExposesLoadingEmptyOfflineAndErrorFixtures() throws Exception {
        waitForText("Offline").click();
        assertTrue(waitForText("Du bist offline").isDisplayed());
        assertScreenMatchesGolden(
            GOLDEN_PREFIX + "offlineFeed_feed__offline.png",
            "feed-offline-golden-comparison.png"
        );

        waitForText("Fehler").click();
        assertTrue(waitForText("Das hat nicht geklappt").isDisplayed());
        assertTrue(waitForText("Der Feed konnte gerade nicht geladen werden.").isDisplayed());
        assertScreenMatchesGolden(
            GOLDEN_PREFIX + "errorFeed_feed__error.png",
            "feed-error-golden-comparison.png"
        );

        waitForText("Leer").click();
        assertTrue(waitForText("Noch keine Meldungen").isDisplayed());
        assertScreenMatchesGolden(
            GOLDEN_PREFIX + "emptyFeed_feed__empty.png",
            "feed-empty-golden-comparison.png"
        );

        waitForText("Lädt").click();
        assertTrue(waitForText("Nachrichten werden geladen …").isDisplayed());
        assertScreenMatchesGolden(
            GOLDEN_PREFIX + "loadingFeed_feed__loading.png",
            "feed-loading-golden-comparison.png"
        );
    }
}
