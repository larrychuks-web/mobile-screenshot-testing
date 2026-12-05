package com.newsvisuallab.appium;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Map;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertTrue;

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
            String androidUdid = System.getenv("ANDROID_UDID");
            if (androidUdid != null && !androidUdid.isBlank()) {
                options.setUdid(androidUdid);
            }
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
        waitForTextContaining("MORGEN");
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

    protected WebElement waitForTextContaining(String text) {
        return new WebDriverWait(driver, UI_ELEMENT_TIMEOUT)
            .until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                    "new UiSelector().textContains(\"" + escapeUiSelector(text) + "\")"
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

    protected void assertScreenMatchesGolden(String goldenFilename, String screenshotFilename)
        throws IOException {
        Path screenshotDir = Path.of("target", "browserstack-screenshots");
        Files.createDirectories(screenshotDir);
        Path screenshotPath = screenshotDir.resolve(screenshotFilename);
        Files.copy(
            driver.getScreenshotAs(OutputType.FILE).toPath(),
            screenshotPath,
            StandardCopyOption.REPLACE_EXISTING
        );

        Path goldenPath = Path.of(
            "..",
            "app",
            "src",
            "test",
            "snapshots",
            "images",
            goldenFilename
        );
        BufferedImage expected = ImageIO.read(goldenPath.toFile());
        BufferedImage screenshot = ImageIO.read(screenshotPath.toFile());
        if (expected == null || screenshot == null) {
            throw new IOException("Unable to read a golden or captured screenshot as PNG.");
        }

        BufferedImage viewport = cropToViewport(screenshot);
        BufferedImage normalized = resize(
            cropToAspect(viewport, (double) expected.getWidth() / expected.getHeight()),
            expected.getWidth(),
            expected.getHeight()
        );
        long comparedPixels = 0;
        long differentPixels = 0;
        for (int y = 0; y < expected.getHeight(); y++) {
            for (int x = 0; x < expected.getWidth(); x++) {
                int expectedPixel = expected.getRGB(x, y);
                if ((expectedPixel >>> 24) == 0) {
                    continue;
                }
                comparedPixels++;
                if (colorDistance(expectedPixel, normalized.getRGB(x, y)) > 48) {
                    differentPixels++;
                }
            }
        }
        if (comparedPixels == 0) {
            throw new IOException("Golden screenshot has no visible pixels: " + goldenPath);
        }

        double differenceRatio = (double) differentPixels / comparedPixels;
        assertTrue(
            differenceRatio <= 0.28,
            () -> String.format(
                "Screenshot differs from golden %s by %.1f%% (maximum 28%%). Captured image: %s",
                goldenFilename,
                differenceRatio * 100,
                screenshotPath
            )
        );
    }

    private BufferedImage cropToViewport(BufferedImage screenshot) {
        Object capability = driver.getCapabilities().getCapability("appium:viewportRect");
        if (!(capability instanceof Map<?, ?>)) {
            capability = driver.getCapabilities().getCapability("viewportRect");
        }
        if (!(capability instanceof Map<?, ?> viewport)) {
            return screenshot;
        }

        Rectangle bounds = new Rectangle(
            coordinate(viewport, "left"),
            coordinate(viewport, "top"),
            coordinate(viewport, "width"),
            coordinate(viewport, "height")
        ).intersection(new Rectangle(0, 0, screenshot.getWidth(), screenshot.getHeight()));
        if (bounds.isEmpty()) {
            return screenshot;
        }
        return screenshot.getSubimage(bounds.x, bounds.y, bounds.width, bounds.height);
    }

    private static BufferedImage cropToAspect(BufferedImage image, double targetAspect) {
        double imageAspect = (double) image.getWidth() / image.getHeight();
        if (imageAspect > targetAspect) {
            int width = (int) Math.round(image.getHeight() * targetAspect);
            return image.getSubimage((image.getWidth() - width) / 2, 0, width, image.getHeight());
        }
        int height = (int) Math.round(image.getWidth() / targetAspect);
        return image.getSubimage(0, 0, image.getWidth(), height);
    }

    private static int coordinate(Map<?, ?> viewport, String name) {
        Object value = viewport.get(name);
        return value instanceof Number number ? number.intValue() : 0;
    }

    private static BufferedImage resize(BufferedImage image, int width, int height) {
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = resized.createGraphics();
        try {
            graphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );
            graphics.drawImage(image, 0, 0, width, height, null);
        } finally {
            graphics.dispose();
        }
        return resized;
    }

    private static int colorDistance(int first, int second) {
        int redDifference = Math.abs(((first >>> 16) & 0xFF) - ((second >>> 16) & 0xFF));
        int greenDifference = Math.abs(((first >>> 8) & 0xFF) - ((second >>> 8) & 0xFF));
        int blueDifference = Math.abs((first & 0xFF) - (second & 0xFF));
        return Math.max(redDifference, Math.max(greenDifference, blueDifference));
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
