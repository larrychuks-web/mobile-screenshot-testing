package com.newsvisuallab.appium;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FixtureNewsDataSourceAppiumTest extends BrowserStackAppTest {
    @Test
    void populatedFixtureDisplaysStableNewsContentAcrossFeedItemTypes() throws Exception {
        waitForText("EILMELDUNG");
        waitForText("Bundestag einigt sich auf neues Zukunftspaket");
        waitForText("Liveticker");
        captureScreenshot("fixture-populated-feed.png");
        assertTrue(scrollToText("Koalition stellt Eckpunkte in Berlin vor").isDisplayed());

        assertTrue(scrollToText("Ein neuer Morgen für die Innenstadt").isDisplayed());
        assertTrue(scrollToText("Die wichtigsten Beschlüsse im Überblick").isDisplayed());
        assertTrue(scrollToText("Vor Ort: So verändert sich das Quartier").isDisplayed());
        assertTrue(scrollToText("Mehr Energie für morgen").isDisplayed());
        assertTrue(scrollToText("Die stille Revolution auf Deutschlands Schienen").isDisplayed());
    }

    @Test
    void scenarioSelectorExposesLoadingEmptyOfflineAndErrorFixtures() throws Exception {
        waitForText("Offline").click();
        assertTrue(waitForText("Du bist offline").isDisplayed());
        captureScreenshot("fixture-offline.png");

        waitForText("Fehler").click();
        assertTrue(waitForText("Das hat nicht geklappt").isDisplayed());
        assertTrue(waitForText("Der Feed konnte gerade nicht geladen werden.").isDisplayed());
        captureScreenshot("fixture-error.png");

        waitForText("Leer").click();
        assertTrue(waitForText("Noch keine Meldungen").isDisplayed());

        waitForText("Lädt").click();
        assertTrue(waitForText("Nachrichten werden geladen …").isDisplayed());
    }
}
