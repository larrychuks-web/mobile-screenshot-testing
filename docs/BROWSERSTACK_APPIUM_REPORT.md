# BrowserStack Appium Execution Report

**Run date:** 2026-12-04
**Command:** `cd appium && npm run test:browserstack`
**Result:** Passed — 4 tests, 0 failures, 0 errors, 0 skipped.
**Device:** Samsung Galaxy S22, Android 12 (BrowserStack App Automate).

The launcher loaded the BrowserStack credentials from the repository `.env`,
uploaded the current Android debug APK, and started two Java/JUnit Appium test
classes on BrowserStack. Credential values are intentionally not included in
this report or command output.

| Test class | Tests | Result |
|---|---:|---|
| `FixtureNewsDataSourceAppiumTest` | 2 | Passed |
| `NewsComponentsSnapshotAppiumTest` | 2 | Passed |

The fixture tests checked fixed breaking-news and live-ticker text, all feed
item types (image/no-image article, video, synthetic ad and premium), and the
offline, error, empty and loading states. The component tests checked the
breaking banner/ticker and the light-to-dark theme toggle.

Actual device screenshots are retained under
[`browserstack-evidence/`](browserstack-evidence/). Local Maven XML/text
reports and screenshot copies are available under the ignored
`appium/target/` directory. The first run exposed an incorrect expected video
headline prefix, and the next run exposed non-overwriting local screenshot
copies; both were corrected before the final passing run.

`npm audit --omit=dev` reports zero vulnerabilities after updating Axios and
FormData to patched versions.
