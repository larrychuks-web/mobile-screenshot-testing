# Mobile QA Test Execution Report

**Report date:** 2026-12-04
**Scope:** Android NewsVisualLab module and available local verification
**Overall status:** **Android/Paparazzi locally verified; BrowserStack Appium regression failure is expected on `visual_regression`**

## Summary

The `app` module builds and launches on the attached Pixel 6a (Android 17). The Paparazzi suite renders the application’s actual Compose components and feed states against 15 committed PNG references. The last verification run passed all 19 unit and screenshot tests. Android Lint completed with no errors and one dependency-version advisory.

The BrowserStack Appium run is executed against the intentional padding regression
on `visual_regression`. Its one banner-layout failure is expected; four functional
checks passed. iOS and hosted GitHub Actions remain unverified.

## Environment and evidence

| Item | Observed value |
|---|---|
| Gradle wrapper | 9.9.3 |
| Java | 27.0.1.1 |
| Android SDK | Platform 37.0; build tools 36.0.0 |
| Connected device | Pixel 6a, Android 17 (ADB device `26021JEGR10676`) |
| Android app ID | `com.newsvisuallab` |
| Paparazzi device config | Pixel 5, locale `de-rDE`, base font scale 1.0; system UI hidden |
| Snapshot references | 15 PNGs in `app/src/test/snapshots/images/` |
| Latest Gradle test report | `app/build/reports/tests/testDebugUnitTest/index.html` |
| Latest Paparazzi report | `app/build/reports/paparazzi/debug/index.html` |
| Latest lint report | `app/build/reports/lint-results-debug.txt` |
| Debug APK | `app/build/outputs/apk/debug/app-debug.apk` (build output; ignored, not committed) |

## Executed Gradle checks

| Exact command | Result | Evidence / notes |
|---|---|---|
| `./gradlew :app:compileDebugKotlin --no-daemon` | **PASS** | Compose app source compiled. |
| `./gradlew :app:recordPaparazziDebug --no-daemon` | **PASS** | Recorded the 15 Paparazzi reference images; this is an explicit golden-update action. |
| `./gradlew :app:verifyPaparazziDebug :app:lintDebug :app:assembleDebug --no-daemon` | **PASS** | Latest run: 19 tests, 0 failures; lint 0 errors / 1 warning; debug APK assembled. Paparazzi comparison passed. |
| `./gradlew :app:installDebug --no-daemon` | **PASS** | Installed on connected Pixel 6a, Android 17. |
| `./gradlew :app:testDebugUnitTest :app:verifyPaparazziDebug --rerun-tasks` | **PASS** | Forced rerun: 31 tasks executed, 19 tests passed, 15 goldens matched. |
| Controlled visual regression | **PASS/FAIL demonstrated** | Changed breaking-banner vertical padding from `16.dp` to `32.dp`; verification found 3 failures. Reverted and forced rerun passed. Evidence in `docs/visual-regression-demo/`. |
| `cd appium && npm install` | **PASS** | Generated/updated `appium/package-lock.json`; `npm audit` reports zero vulnerabilities. |
| `cd appium && npm run test:java:compile` | **PASS** | Maven compiled three Java Appium test sources. |
| `cd appium && BROWSERSTACK_FORCE_UPLOAD=1 npm run test:browserstack` | **EXPECTED FAIL on `visual_regression`** | 5 tests: 4 passed, 1 intentional failure. Banner measured 369 px high versus the 337 px bound; see `docs/BROWSERSTACK_APPIUM_REPORT.md`. |

After installation, `adb shell am start -n com.newsvisuallab/.MainActivity` delivered the launch intent to the app’s foreground activity; `adb shell pidof com.newsvisuallab` returned a live process ID and `dumpsys` reported `com.newsvisuallab/.MainActivity` as top resumed.

The one lint warning is `GradleDependency`: Compose BOM `2025.12.00` is older than `2026.12.00`. The latter resolves Compose artifacts requiring compile SDK 37.1, while this environment has Android platform 37.0. The BOM remains pinned to the version that builds with the installed SDK.

## Resolved implementation-time failures

- The first `./gradlew projects --no-daemon` attempt failed because `settings.gradle.kts` already included `:app` before its directory had been created. The module now configures and builds.
- An initial fixture assertion expected two article entries; the fixture intentionally contains three (including the long-headline article). The assertion was corrected.
- One Paparazzi run ended with `java.io.EOFException`; a subsequent recording and verification completed successfully.
- Paparazzi requires the resource locale qualifier `de-rDE`; the initial `de-DE` config failed with a null locale qualifier and was corrected.
- Compose BOM `2026.12.00` was rejected by AAR metadata because its Compose artifacts require compile SDK 37.1; the project returned to `2025.12.00`, which passes with installed SDK 37.0.

## Remaining blockers and unverified scope

| Check | Status | What remains |
|---|---|---|
| iOS XCTest / SnapshotTesting | **Blocked** | No iOS app target or executed iOS test environment is part of this Android workstream. |
| Android instrumentation / Appium | **Verified on BrowserStack** | Four functional checks passed; the added regression-specific banner bound check failed as expected on `visual_regression`. |
| BrowserStack | **Executed; expected failure** | Galaxy S22 / Android 12. 5 tests, 4 passed, 1 regression assertion failed. |
| Intentional visual regression and diff | **Verified** | The committed 32 dp padding regression caused 3 Paparazzi failures in the local demonstration and the expected BrowserStack banner-height failure on this branch. |
| GitHub Actions | **Not executed remotely** | Local verification is recorded; no hosted workflow run is evidence of success. |
| Accessibility / TalkBack | **Not run** | No automated accessibility audit or manual TalkBack assessment was executed. |
| Additional device matrix | **Not run** | Paparazzi goldens use Pixel 5; no tablet, foldable, landscape, or second-density golden suite is included. |
| Allure HTML report | **Blocked locally** | The Allure Gradle plugin is incompatible with `dependencyResolutionManagement.repositoriesMode=FAIL_ON_PROJECT_REPOS`; no Allure HTML report is claimed. JUnit XML and Gradle/Paparazzi HTML reports are available. |

No CI/build outputs are tracked. `git ls-files` contained no paths under `build/` or `.gradle/`, and no APKs.
