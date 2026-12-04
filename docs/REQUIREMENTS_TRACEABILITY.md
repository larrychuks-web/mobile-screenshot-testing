# Requirements Traceability

**Assessment date:** 2026-12-04

Status policy: **Verified** requires executed evidence, **Implemented** means code/configuration exists but has not passed an end-to-end check, and **Blocked** means the required platform/environment is unavailable.

| Challenge requirement | Implementation evidence | Relevant check | Evidence | Status |
|---|---|---|---|---|
| Written iOS/Android strategy | `docs/SCREENSHOT_TESTING_STRATEGY.md`, `docs/PRODUCTION_INTEGRATION_GUIDE.md` | Documentation review | Strategy and iOS XCTest plan | Implemented |
| Android working demo | `app/`, real Compose components | `./gradlew :app:assembleDebug` | Debug APK build | Verified |
| Deterministic fixtures | `FixtureNewsDataSource.kt`, `NewsFixtures` | `FixtureNewsDataSourceTest` | 4 fixture/repository tests | Verified |
| Breaking banner, light/dark | `NewsCards.kt`, snapshot test | Paparazzi verify | Golden PNG plus pass/fail evidence | Verified |
| Live ticker | `LiveTickerCard`, fixture | Paparazzi verify | Committed golden | Verified |
| Teasers and video/ad/premium | `NewsCards.kt`, fixtures | Paparazzi verify | 6 component goldens | Verified |
| Long German headline and large font | `longGermanHeadlineNarrowScreenLargeFont` | Paparazzi verify | 320 dp/1.3 font snapshot | Verified |
| Loading, empty, offline, error, populated states | `NewsFeedScreen`, fixture states | Paparazzi verify | 5 feed-state goldens | Verified |
| 15 reference PNGs | `app/src/test/snapshots/images/` | Forced rerun | 19 tests, 0 failures | Verified |
| Controlled visual regression | `NewsCards.kt`, demo evidence folder | Temporary 16 dp -> 32 dp change | 3 failing snapshots; reverted; rerun passed | Verified |
| Android lint | Gradle lint task | `:app:lintDebug` | 0 errors, 1 dependency advisory | Verified |
| Connected Pixel 6a launch | ADB install/start/screenshot | `:app:installDebug` | Live app screenshot at `docs/visual-regression-demo/pixel-6a-feed.png` | Verified |
| iOS XCTest/SnapshotTesting | Strategy and Swift example only | No Xcode project/test target | No XCTest execution | Blocked |
| Additional device/size matrix | Pixel 5 config plus 320 dp/1.3 override | No physical matrix | No separate profiles or devices | Blocked |
| Java Appium smoke suite | `appium/src/test/java/com/newsvisuallab/appium/` | `cd appium && npm run test:browserstack` | Four functional checks pass; one regression-specific layout assertion fails on `visual_regression` | Verified |
| BrowserStack cloud | APK uploader and Java Appium suite | `BROWSERSTACK_FORCE_UPLOAD=1 npm run test:browserstack` | 5 tests; 4 passed, 1 expected padding-regression failure on Galaxy S22 / Android 12 | Verified |
| Hosted GitHub Actions | 3 workflow YAML files | GitHub runner not executed | No hosted run | Blocked |
| Allure HTML | JUnit/Paparazzi reports exist | Allure plugin task unavailable | No Allure HTML evidence | Blocked |
| Accessibility audit | No semantic/contrast automation | Manual/TalkBack not run | No accessibility evidence | Blocked |
