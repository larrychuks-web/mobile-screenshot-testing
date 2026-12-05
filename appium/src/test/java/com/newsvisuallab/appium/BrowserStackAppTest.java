package com.newsvisuallab.appium;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Map;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

abstract class BrowserStackAppTest {
    protected static AndroidDriver driver;
    private static final String APP_PACKAGE = "com.newsvisuallab";
    private static final Duration UI_ELEMENT_TIMEOUT = Duration.ofSeconds(90);

    @BeforeAll
    static void startBrowserStackSession() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
            .setAutomationName("UiAutomator2")
            .setAutoGrantPermissions(true);

        String browserStackAppId = System.getenv("BROWSERSTACK_APP_ID");
        if (browserStackAppId != null && !browserStackAppId.isBlank()) {
            options.setDeviceName("Samsung Galaxy S22")
                .setPlatformVersion("12.0")
                .setApp(browserStackAppId);
            options.setCapability("bstack:options", Map.of(
                "userName", requiredEnvironment("BROWSERSTACK_USERNAME"),
                "accessKey", requiredEnvironment("BROWSERSTACK_ACCESS_KEY"),
                "projectName", "NewsVisualLab",
                "buildName", "NewsVisualLab Appium fixture and UI tests",
                "sessionName", getClassName(),
                "debug", true,
                "networkLogs", true
            ));
            driver = new AndroidDriver(
                new URL("https://hub-cloud.browserstack.com/wd/hub"),
                options
            );
        } else {
            options.setDeviceName(System.getenv().getOrDefault(
                "ANDROID_DEVICE_NAME",
                "emulator-5554"
            )).setApp(requiredEnvironment("APP_PATH"));
            driver = new AndroidDriver(
                new URL(requiredEnvironment("APPIUM_URL")),
                options
            );
        }
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    @BeforeEach
    void relaunchApp() {
        driver.terminateApp(APP_PACKAGE);
        driver.activateApp(APP_PACKAGE);
        waitForText("MORGEN");
    }

    @AfterAll
    static void stopBrowserStackSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected WebElement waitForText(String text) {
        return new WebDriverWait(driver, UI_ELEMENT_TIMEOUT)
            .until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"" + escapeUiSelector(text) + "\")"
                )
            ));
    }

    protected WebElement scrollToText(String text) {
        return new WebDriverWait(driver, UI_ELEMENT_TIMEOUT)
            .until(currentDriver -> currentDriver.findElement(
                AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".setAsVerticalList()"
                        + ".scrollIntoView(new UiSelector().text(\""
                        + escapeUiSelector(text) + "\"))"
                )
            ));
    }

    protected void captureScreenshot(String filename) throws IOException {
        Path screenshotDir = Path.of("target", "browserstack-screenshots");
        Files.createDirectories(screenshotDir);
        Files.copy(
            driver.getScreenshotAs(OutputType.FILE).toPath(),
            screenshotDir.resolve(filename),
            StandardCopyOption.REPLACE_EXISTING
        );
    }

    private static String requiredEnvironment(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(name + " is required for BrowserStack tests.");
        }
        return value;
    }

    private static String getClassName() {
        return StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE)
            .getCallerClass()
            .getSimpleName();
    }

    private static String escapeUiSelector(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
