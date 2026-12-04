# 3-5 Minute Demo Walkthrough

1. Explain that NewsVisualLab is an original synthetic Android news feed, not
   a copy of BILD or WELT.
2. Show the real Compose components: breaking banner, ticker, cards, video,
   ad, premium content, and feed states.
3. Explain fixture injection through `NewsDataSource` and `NewsRepository`,
   fixed locale/data, local illustrations, and disabled network dependence.
4. Open `NewsComponentsSnapshotTest.kt` and explain 15 Paparazzi baselines.
5. Show the passing unit and Paparazzi run.
6. Explain and show the controlled padding regression:
   `16.dp` -> `32.dp`, 3 snapshot failures, expected/actual/delta images.
7. Show the reverted baseline rerun and Pixel 6a app capture.
8. Explain GitHub Actions: local PR/main gates, visual-regression path,
   guarded BrowserStack lane, and artifacts.
9. Explain iOS and production integration: SwiftUI, XCTest,
   `swift-snapshot-testing`, repository injection, and rollout without fixture
   data in release builds.
