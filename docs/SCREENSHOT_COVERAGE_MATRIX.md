# Screenshot Coverage Matrix

**Assessment date:** 2026-12-04
**Android snapshot result:** 15 Paparazzi goldens verified; 19 total unit/snapshot tests passed, 0 failures.
**Reference configuration:** Pixel 5, locale `de-rDE`, base font scale 1.0, system UI hidden; light/dark appearance is explicitly selected in each rendered UI.
**Runtime check:** APK installed and launched on Pixel 6a / Android 17. This was not an automated on-device screenshot test.

## Scenario coverage

| Scenario | Deterministic fixture | Android snapshot coverage | iOS status | Notes |
|---|---|---|---|---|
| Populated feed | `NewsFixtures.populatedFeed` | **Verified** — `populatedFeed` | Blocked | Renders actual `NewsFeedScreen`; captures the screen viewport, not a full scroll recording. |
| Breaking banner | `NewsFixtures.breakingNews` | **Verified** — light and dark | Blocked | Fixed headline and publication label. |
| Live ticker | `NewsFixtures.liveTicker` | **Verified** — two ticker entries | Blocked | Fixed headlines and `10:42` / `10:36` labels. |
| Article with image | `NewsFixtures.articleWithImage` | **Verified** | Blocked | Local Canvas illustration; no remote image. |
| Article without image | `NewsFixtures.articleWithoutImage` | **Verified** | Blocked | Exercises the image-free card layout. |
| Video teaser | `NewsFixtures.video` | **Verified** | Blocked | Local illustration, play treatment, fixed `03:24` duration. |
| Advertisement | `NewsFixtures.advertisement` | **Verified** | Blocked | Clearly labelled synthetic sponsor; no ad network. |
| Premium teaser | `NewsFixtures.premium` | **Verified** — dark snapshot and populated light feed | Blocked | Original Morgen+ sample badge and content. |
| Long German headline | `NewsFixtures.longHeadlineArticle` | **Verified** — standard and narrow/large-font snapshots | Blocked | Large-font case uses 1.3 Compose font scale and 320 dp card width within the Pixel 5 renderer. It is not a separate device profile. |
| Loading | `FeedScenario.Loading` | **Verified** — full feed screen | Blocked | Static indicator and skeletons; no animated timing dependency. |
| Empty | `FeedScenario.Empty` | **Verified** — full feed screen | Blocked | Local fixture state. |
| Offline | `FeedScenario.Offline` | **Verified** — full feed screen | Blocked | Local fixture state; does not simulate radio/network disconnection. |
| Error | `FeedScenario.Error` | **Verified** — full feed screen | Blocked | Fixed error text and retry action. |
| Light appearance | Explicit `NewsVisualLabTheme(darkTheme = false)` | **Verified** | Blocked | Covers component and feed snapshots. |
| Dark appearance | Explicit `NewsVisualLabTheme(darkTheme = true)` | **Verified** | Blocked | Breaking and premium component goldens. No full-feed dark golden yet. |

Snapshot methods live in `app/src/test/java/com/newsvisuallab/screenshots/NewsComponentsSnapshotTest.kt`; fixture and repository checks are in `app/src/test/java/com/newsvisuallab/data/FixtureNewsDataSourceTest.kt`. Goldens are in `app/src/test/snapshots/images/`.

## Determinism and architecture

- `FixtureNewsDataSource` supplies explicit fixture states through `NewsRepository` / `DefaultNewsRepository`; UI components do not fetch network data.
- Headline, ticker, and publication labels are fixed Kotlin fixture values; no wall-clock timestamp or random data is used.
- Editorial illustrations are drawn locally by `EditorialIllustration`; snapshots have no external asset or network dependency.
- Paparazzi uses a fixed Pixel 5 configuration, `de-rDE` resource locale, font scale 1.0, and hidden system UI. Light/dark are selected explicitly in the test. The enlarged-text test overrides Compose density to 1.3.
- Baselines were recorded explicitly and then checked with `verifyPaparazziDebug`. Ordinary verification compares against the PNGs; it does not regenerate them.

## Coverage gaps and blocked work

| Area | Status |
|---|---|
| Android device screenshot/interaction test | **Verified on BrowserStack** — four Java Appium tests passed on Samsung Galaxy S22 / Android 12; screenshots are saved in `docs/browserstack-evidence/`. |
| Additional physical sizes, densities, landscape, tablet/foldable | **Not covered** — no second Paparazzi device profile or device matrix. |
| Full-feed dark appearance | **Not covered** — dark snapshots currently target breaking and premium components. |
| Accessibility semantics, contrast automation, TalkBack | **Not verified** — no accessibility test/audit run is claimed. |
| iOS XCTest / SnapshotTesting | **Blocked** — no iOS test execution in this workstream. |
| Appium or BrowserStack | **Verified** — Java Appium suite passed on BrowserStack; this does not replace Paparazzi pixel baselines. |
| Controlled regression, failing visual diff, fix-and-rerun evidence | **Verified locally** — `32.dp` banner padding caused 3 snapshot failures; revert plus forced rerun passed. Evidence is in `docs/visual-regression-demo/`. |
| Hosted CI execution | **Not verified** — local Gradle checks are not a GitHub Actions run. |

The sample uses original synthetic `MORGEN` branding and programmatically drawn illustrations; it does not reproduce Axel Springer product branding or use production news content.
